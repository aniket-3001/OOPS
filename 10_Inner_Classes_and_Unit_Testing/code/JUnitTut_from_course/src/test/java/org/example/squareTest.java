package org.example;

//import junit.framework.TestCase;
//import junit.framework.TestSuite;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class squareTest {
    @Test
    public void test(){
        Calc obj = new Calc();
        int res1 = obj.square(3);
        int res2 = obj.square(-4);
        int res3 = obj.square(11);
        assertEquals(12,res1);
        assertEquals(16,res2);
        assertEquals(121,res3);
    }
}
