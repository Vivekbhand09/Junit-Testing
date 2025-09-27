package com.learning.service;

import org.junit.jupiter.api.*;

// All about JUNIT-5
public class CalculatorServiceTestJUnit5 {

    // execute the logic before all test cases
@BeforeAll
    public static void init(){
        System.out.println("This is single time logic ");
    }

    @AfterAll
    public static void cleanup(){
        System.out.println("After all Test cases ");
    }

    @BeforeEach
    public void beforeEachTestCase(){
        System.out.println("Before Each");
    }

    @AfterEach
    public void afterEachTestCase(){
        System.out.println("After Each");
    }


    @Test
    @DisplayName("This is Addition  ")
    public void addTwoNumbersTest(){
        System.out.println("First Test Case");
        int actualResult=CalculatorService.addTwoNumbers(12,12);
       int expected=24;
        Assertions.assertEquals(expected,actualResult,"Test fails");
    }


    @Test
    @Disabled
    public void anyNumbersTest(){
        System.out.println("Second Test Case");
    int result=CalculatorService.sumAnyNumbers(12,122,121,21);
    int expectedResult=276;
    Assertions.assertEquals(expectedResult,result);
    }

//
//    @Tag
//    @Nested
//    @TestFactory

}
