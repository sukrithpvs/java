package com.example;

//import org.junit.Test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class testsalary {
    salarycalculator obj = new salarycalculator();

    @Test
    public void test1() {
        // obj.calsal('A');
        assertEquals(11000, obj.calsal('A'));
    }

    @Test
    public void test2() {
        // obj.calsal('A');
        assertEquals(12000, obj.calsal('B'));

    }
//    @Test
//    public void test3() {
//        // obj.calsal('A');
//        assertEquals(102000, obj.calsal('B'));
//
//    }


    @Test
    public void test4(){
        assertEquals(0,obj.callaeve(332));
    }



}




