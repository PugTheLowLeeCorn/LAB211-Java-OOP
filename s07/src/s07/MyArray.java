/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s07;

import java.util.Random;

/**
 * Represents an integer array and provides methods to generate and display
 * array elements.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 10/08/2026
 */
public class MyArray {

    // Integer array is stored inside MyArray object
    private int[] array;

    /**
     * Creates a MyArray object with the given size.
     *
     * @param size size of array
     */
    public MyArray(int size) {
        // Create integer array with given size
        array = new int[size];
    }

    /**
     * Generates random values for all elements of the array.
     */
    public void generateArray() {
        // Create Random object
        Random random = new Random();

        // Traverse all positions in array
        for (int i = 0; i < array.length; i++) {
            // Generate random value from 0 to array length - 1
            array[i] = random.nextInt(array.length);
        }
    }

    /**
     * Gets the number of elements in the array.
     *
     * @return length of array
     */
    public int getLength() {
        // Return number of elements in array
        return array.length;
    }

    /**
     * Gets the value at a specified index.
     *
     * @param index position of element
     * @return value at specified index
     */
    public int getValue(int index) {
        // Return value at specified index
        return array[index];
    }

    /**
     * Displays all elements of the array.
     */
    public void displayArray() {
        // Display opening bracket
        System.out.print("[");

        // Traverse all elements in array
        for (int i = 0; i < array.length; i++) {
            // Display current element
            System.out.print(array[i]);

            // Check if current element is not the last element
            if (i < array.length - 1) {
                // Display separator between elements
                System.out.print(", ");
            }
        }

        // Display closing bracket and move to next line
        System.out.println("]");
    }
}
