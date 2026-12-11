package chapter6;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * CMSC 201 - Project 6
 * Tests the isPrime method in PrimeNumberMethod.
 *
 * @author Thu Nguyen
 */
public class PrimeNumberMethodTest {

    /**
     * Tests whether 2 is prime.
     */
    @Test
    public void testPrimeNumberTwo() {
        assertTrue(PrimeNumberMethod.isPrime(2));
    }

    /**
     * Tests whether 3 is prime.
     */
    @Test
    public void testPrimeNumberThree() {
        assertTrue(PrimeNumberMethod.isPrime(3));
    }

    /**
     * Tests whether 4 is not prime.
     */
    @Test
    public void testNonPrimeNumberFour() {
        assertFalse(PrimeNumberMethod.isPrime(4));
    }

    /**
     * Tests whether 9 is not prime.
     */
    @Test
    public void testNonPrimeNumberNine() {
        assertFalse(PrimeNumberMethod.isPrime(9));
    }

    /**
     * Tests whether 11 is prime.
     */
    @Test
    public void testPrimeNumberEleven() {
        assertTrue(PrimeNumberMethod.isPrime(11));
    }

    /**
     * Tests whether 25 is not prime.
     */
    @Test
    public void testNonPrimeNumberTwentyFive() {
        assertFalse(PrimeNumberMethod.isPrime(25));
    }
}