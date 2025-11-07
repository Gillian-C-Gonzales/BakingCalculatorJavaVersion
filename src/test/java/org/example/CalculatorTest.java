package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class CalculatorTest {
    @Test
    @DisplayName("Intiallize ")
    void RESP_01_test_01(){
        IngredientList testIngreidentList = new IngredientList();

        assertEquals(0,testIngreidentList.getSize());

    }
}
