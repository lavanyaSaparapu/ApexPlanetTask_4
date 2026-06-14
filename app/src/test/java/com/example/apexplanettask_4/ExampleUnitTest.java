package com.example.apexplanettask_4;

import org.junit.Test;

import static org.junit.Assert.*;

public class ExampleUnitTest {

    @Test
    public void addition_isCorrect() {
        assertEquals(4, 2 + 2);
    }

    @Test
    public void title_isNotNull() {

        String title = "delectus aut autem";

        assertNotNull(title);
    }
}