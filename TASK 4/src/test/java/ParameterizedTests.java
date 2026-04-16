package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class ParameterizedTests {

    Calculator calc = new Calculator();

    @ParameterizedTest
    @CsvSource({
            "2,3,5",
            "5,5,10",
            "1,1,2"
    })
    void testAddParameterized(int a, int b, int expected) {
        assertEquals(expected, calc.add(a, b));
    }
}