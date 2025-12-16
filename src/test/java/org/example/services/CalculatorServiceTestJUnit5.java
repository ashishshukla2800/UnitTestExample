package org.example.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorServiceTestJUnit5 {


    @Test
    public void addTwoNumbersTest(){

        int actualResult = CalculatorService.addTwoNumbers(12 , 20);
        int expectedResult = 32;
        Assertions.assertEquals(expectedResult, actualResult, "Did not matched");
    }

    @Test
    public void addAnyNumbersTest(){

    }
}
