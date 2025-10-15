package com.comarch.szkolenia.maven;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    @Disabled
    public void addTest() {
        int a = 5;
        int b = 7;
        Calculator calculator = new Calculator();
        int expected = 12;

        int actual = calculator.add(a, b);

        Assertions.assertEquals(expected, actual);
    }
}
