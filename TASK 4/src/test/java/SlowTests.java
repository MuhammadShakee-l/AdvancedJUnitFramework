package com.example;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("slow")
public class SlowTests {

    @Test
    void slowTest() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("Slow test executed");
    }
}