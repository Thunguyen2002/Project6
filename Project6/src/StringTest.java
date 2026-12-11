/*
 * Class: CMSC 201
 * Name : Thu Nguyen
 * Project: Project 6
 * Program: StringTest
 * Description: Tests four methods of the Java String class.
 */

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * This class tests four methods of the String class.
 */
public class StringTest {

    /**
     * Tests the length() method.
     */
    @Test
    public void testLength() {
        String word = "Hello";
        assertEquals(5, word.length());
    }

    /**
     * Tests the charAt() method.
     */
    @Test
    public void testCharAt() {
        String word = "Hello";
        assertEquals('H', word.charAt(0));
        assertEquals('o', word.charAt(4));
    }

    /**
     * Tests the substring() method.
     */
    @Test
    public void testSubstring() {
        String word = "Hello World";
        assertEquals("Hello", word.substring(0, 5));
        assertEquals("World", word.substring(6));
    }

    /**
     * Tests the indexOf() method.
     */
    @Test
    public void testIndexOf() {
        String word = "Hello World";
        assertEquals(0, word.indexOf("Hello"));
        assertEquals(6, word.indexOf("World"));
        assertEquals(-1, word.indexOf("Java"));
    }
}



