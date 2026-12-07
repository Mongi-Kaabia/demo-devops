
package com.beedigital.beestore.service;

import com.beedigital.beestore.BadPractice;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BadPracticeTest {

    private final BadPractice badPractice = new BadPractice();

    @Test
    @DisplayName("Calculer le prix total")
    void calculatePrice() {
        assertEquals(200.0, badPractice.calculatePrice(100.0, 2));
    }

    @Test
    @DisplayName("Calculer le montant total")
    void calculateTotal() {
        assertEquals(150.0, badPractice.calculateTotal(50.0, 3));
    }

    @Test
    @DisplayName("Exécuter les méthodes d'affichage et de traitement")
    void executeDisplayAndProcessMethods() {
        badPractice.displayMessage();
        badPractice.showMessage();
        badPractice.processData();
    }
}
