package top_interview_150.math;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PowXNTest {
    @Test
    public void example1Test() {
        assertEquals(1024.0, new PowXN().myPow(2.0, 10));
    }

    @Test
    public void example2Test() {
        assertEquals(9.261000000000001, new PowXN().myPow(2.1, 3));
    }

    @Test
    public void example3Test() {
        assertEquals(0.25, new PowXN().myPow(2.0, -2));
    }

    @Test
    public void example4Test() {
        assertEquals(1.0, new PowXN().myPow(1.0, -2147483648));
    }

    @Disabled
    @Test
    public void example5Test() {
        assertEquals(191.06370, new PowXN().myPow(-0.9999999968539456, -1669585506));
    }
}
