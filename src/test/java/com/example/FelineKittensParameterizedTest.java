package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineKittensParameterizedTest {

    private final int kittensCount;

    public FelineKittensParameterizedTest(int kittensCount) {
        this.kittensCount = kittensCount;
    }

    @Parameterized.Parameters(name = "Количество котят: {0}")
    public static Object[][] getKittensCount() {
        return new Object[][]{
                {0},
                {1},
                {5},
        };
    }

    @Test
    public void getKittensWithArgumentReturnsSameCount() {
        Feline feline = new Feline();
        assertEquals(kittensCount, feline.getKittens(kittensCount));
    }
}
