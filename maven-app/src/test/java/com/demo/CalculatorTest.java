package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {
    Calculator calc = new Calculator();

    @Test void testAdd()      { assertEquals(6, calc.add(2, 3)); }
    @Test void testSubtract() { assertEquals(1, calc.subtract(3, 2)); }
    @Test void testMultiply() { assertEquals(6, calc.multiply(2, 3)); }
}