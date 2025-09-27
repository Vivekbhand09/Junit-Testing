package com.learning.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestCases{

    @Test
    void testAddTwoNumbers() {
        assertEquals(7, CalculatorService.addTwoNumbers(3, 4), "3 + 4 should be 7");
        assertEquals(-1, CalculatorService.addTwoNumbers(3, -4), "3 + (-4) should be -1");
    }

    @Test
    void testProductTwoNumbers() {
        assertEquals(12, CalculatorService.productTwoNumbers(3, 4), "3 * 4 should be 12");
        assertEquals(0, CalculatorService.productTwoNumbers(3, 0), "Multiplication with 0 should be 0");
        assertEquals(-12, CalculatorService.productTwoNumbers(-3, 4), "(-3) * 4 should be -12");
    }

    @Test
    void testDivideTwoNumbers_Normal() {
        assertEquals(5, CalculatorService.divideTwoNumbers(10, 2), "10 / 2 should be 5");
    }

    @Test
    void testDivideTwoNumbers_Exception() {
        assertThrows(ArithmeticException.class,
                () -> CalculatorService.divideTwoNumbers(10, 0),
                "Division by zero should throw ArithmeticException");
    }

    @Test
    void testSumAnyNumbers() {
        assertEquals(10, CalculatorService.sumAnyNumbers(1, 2, 3, 4), "Sum should be 10");
        assertEquals(0, CalculatorService.sumAnyNumbers(), "Empty input should return 0");
        assertEquals(-6, CalculatorService.sumAnyNumbers(-1, -2, -3), "Sum should be -6");
    }
}
