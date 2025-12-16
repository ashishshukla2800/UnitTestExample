package org.example.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class AssertExample {
    //Assertion - means validating 'actual result' with 'expected result'
    //Assertion class in JUnit5

    //test boolean
    @Test
    public void test0() {
    boolean value = true;
    Assertions.assertTrue(value);
    }

    //test iterable(collection)
    @Test
    public void test1() {
        List list1 = Arrays.asList(1,2,3,4);
        List list2 = Arrays.asList(1,2,3,4);
        Assertions.assertIterableEquals(list2, list1);
    }
    //test Exception Type
    @Test
    public void test2() {
        Assertions.assertThrows(RuntimeException.class, ()-> {
            throw new RuntimeException("This is testing exception");
        });
    }
}
