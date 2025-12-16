package org.example.services;

import org.junit.jupiter.api.*;

public class CalculatorServiceTestJUnit5 {

    //execute the logic before all the test cases
    @BeforeAll
    public static void init(){
        System.out.println("This is single time logic");
    }

    @AfterAll
    public static void cleanUp(){
        System.out.println("Clean after all test cases");
    }

    @BeforeEach
    public void beforeEachTestCase(){
        System.out.println("This is before each test case");
    }
    @AfterEach
    public void afterEachTestCase(){
        System.out.println("This is after each test case");
    }

    @Test
    public void addTwoNumbersTest(){
        System.out.println("first test case");
        int actualResult = CalculatorService.addTwoNumbers(12 , 20);
        int expectedResult = 32;
        Assertions.assertEquals(expectedResult, actualResult, "Did not matched");
    }

    @Test
    public void addAnyNumbersTest(){
        System.out.println("second test case");
        int actualResult = CalculatorService.sumAnyNumber(1,2,3,10);
        int expectedResult = 16;
        Assertions.assertEquals(expectedResult, actualResult);
    }
}
