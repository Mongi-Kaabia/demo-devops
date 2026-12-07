
pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    environment {
        IMAGE = 'beestore'
        TAG = "${BUILD_NUMBER}"
    }

    stages {

        // 1. Compilation du projet
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        // 2. Tests et couverture
        stage('Test') {
            steps {
                sh 'mvn -B verify'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        // 3. Analyse de la qualité du code
        stage('SonarCloud') {
            environment {
                SONAR_TOKEN = credentials('SONAR_TOKEN')
            }
            steps {
                sh '''mvn -B sonar:sonar \
                -Dsonar.host.url=https://sonarcloud.io \
                -Dsonar.organization=VOTRE-ORGANISATION \
                -Dsonar.projectKey=VOTRE-ORGANISATION_beestore'''
            }
        }

        // 4. Construction de l'image Docker
        stage('Docker Build') {
            steps {
                sh 'docker build -f Dockerfile.multistage -t $IMAGE:$TAG .'
            }
        }

        // 5. Publication sur Docker Hub uniquement sur main
        stage('Docker Push') {
            when {
                branch 'main'
            }
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DH_USER',
                        passwordVariable: 'DH_TOKEN'
                    )
                ]) {
                    sh '''
                        echo "$DH_TOKEN" | docker login -u "$DH_USER" --password-stdin

                        docker tag "$IMAGE:$TAG" "$DH_USER/$IMAGE:jenkins-$TAG"

                        docker push "$DH_USER/$IMAGE:jenkins-$TAG"

                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline termine avec succes'
        }
        failure {
            echo "Pipeline en echec : ouvrez le journal de l'etape en rouge"
        }
    }
}
