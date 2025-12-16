//package org.example.services;
//
//import org.junit.*;
//
//import java.util.Date;
//
//
//public class CalculatorServiceTest {
//
//    int counter = 0;
//
//    @BeforeClass
//    public static void init(){
//        System.out.println("Before all test cases : ");
//        System.out.println("Started test : " +new Date());
//        //Connection open/file open
//    }
//
//    @Before
//    public void beforeEach(){
//        System.out.println("Before each test case ");
//        counter=0;
//    }
//
//    //test method of addTwoNumbers
//    @Test
//    public void addTwoNumbersTest(){
//
//        for(int i=0; i<=2; i++){
//            counter +=i;
//        }
//
//        System.out.println("test addTwoNumbers");
//        int result = CalculatorService.addTwoNumbers(12, 18);
//        int expected = 30;
//        System.out.println("Counter into first test case " +counter);
//        Assert.assertEquals(expected, result);
//        //actual result
//        //expected result
//        //result must be same as expected
//    }
//
//    @Test
//    public void sumAnyNumberTest(){
//
//        for(int i=0; i<5; i++){
//            counter+=i;
//        }
//
//        System.out.println("test sumAnyNumber");
//        int result = CalculatorService.sumAnyNumber(2,6,10);
//        int expectedResult = 18;
//        System.out.println("Counter into second test case " +counter);
//        Assert.assertEquals(expectedResult, result);
//
//    }
//
//    @AfterClass
//    public static void cleanup(){
//        //Connection close/file close
//        System.out.println("After all test cases :");
//        System.out.println("End test cases : " +new Date());
//
//    }
//}
