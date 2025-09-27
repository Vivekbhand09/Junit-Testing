package com.learning.service;

import org.junit.*;

import java.util.Date;
  //All About JUNIT-4
public class CalculatorServiceTest {

    int counter=100;
    @BeforeClass
    public static void init(){
        System.out.println("Before all test cases:");
           System.out.println("Started test: " +new Date());
    }

    @Before
    public void beforeEach(){
        System.out.println("Before each test case");
       counter=0;
    }


    //test add method
    @Test(timeout = 2000)
    public void addTwoNumbersTest(){
        for(int i=0;i<=20;i++){
            counter+=i;
        }
        System.out.println("test for addTwoNumbersTest");
        int result= CalculatorService.addTwoNumbers(12,45);
        int expected=57;
        Assert.assertEquals(expected,result);

        System.out.println("counter in first case: "+counter);
    }

    @Test
    public void sumAnyNumbersTest(){
        for(int i=0;i<=100;i++){
            counter+=i;
        }
        System.out.println("test for sumAnyNumbersTest");
        int result =CalculatorService.sumAnyNumbers(2,7,5,8);
        int expectedResilt=22;
        Assert.assertEquals(expectedResilt,result);
        System.out.println("counter in second case: "+counter);
    }

    @AfterClass
    public static void cleanup(){
        System.out.println("After all test cases:");
        System.out.println("End test cases: " +new Date());
    }


//JUNIT-4
//Test
//BeforeClass
//AfterClass
//Before
//After




}
