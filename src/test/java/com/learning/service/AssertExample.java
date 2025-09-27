package com.learning.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Arrays;
import java.util.List;

public class AssertExample {

   //  Assertion- Validating Actual Value With Expected Value

    @Test
    public void test1(){
        System.out.println("Testing some assertion methods ");

        int actual=12;
        int expected=12;
         Overloaded
        Assertions.assertEquals(expected,actual);

        int []actualIntArray={1,2,3,4,5};
        int []expectedIntArray={1,2,3,4,5};
        Assertions.assertArrayEquals(expectedIntArray,actualIntArray);

       String name=new String("Rahul");
       String expectedName=new String("Rahul");
        Assertions.assertSame(expectedName,name);

        Assertions.assertNull();
        Assertions.assertNotNull();
        boolean value=false;
        Assertions.assertTrue(value);

        List<Integer> list1= Arrays.asList(1,2,3,4,5);
        List<Integer>list2= Arrays.asList(1,2,3,4,5);
        Assertions.assertIterableEquals(list1,list2);

        Assertions.assertThrows(RuntimeException.class,()->{
            System.out.println("this is testing executable");
             throw new RuntimeException("THis is testing exception");
        });
    }
}
