package com.example;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderedTests {

    @Test
    @Order(1)
    void step1() {
        System.out.println("Step 1 executed");
    }

    @Test
    @Order(2)
    void step2() {
        System.out.println("Step 2 executed");
    }

    @Test
    @Order(3)
    void step3() {
        System.out.println("Step 3 executed");
    }
}