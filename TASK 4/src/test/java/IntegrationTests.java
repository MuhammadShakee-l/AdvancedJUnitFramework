package com.example;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@Tag("integration")
public class IntegrationTests {

    Calculator calc = new Calculator();

    @Test
    void testDivide() {
        assertEquals(2, calc.divide(10, 5));
    }
}