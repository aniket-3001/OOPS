package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class countATest {
    @Test
    public void Test1(){
        Calc obj = new Calc();
        int res1 = obj.count("Anchorage");
        int res2 = obj.count("ALABAMA");
        int res3 = obj.count("Apple");
        assertEquals(11,res1);
        assertEquals(4,res2);
        assertEquals(9,res3);
    }
//    @Test
//    public void Test2(){
//        Calc obj = new Calc();
//        int res1 = obj.count("banana");
//        assertEquals(3,res1);
//    }
}
