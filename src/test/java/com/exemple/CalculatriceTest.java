package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatriceTest {

    Calculatrice c = new Calculatrice();

    @Test
    void testAddition() {
        assertEquals(5, c.addition(2,3));
    }

    @Test
    void testSoustraction() {
        assertEquals(1, c.soustraction(3,2));
    }

    @Test
    void testMultiplication() {
        assertEquals(6, c.multiplication(2,3));
    }
}