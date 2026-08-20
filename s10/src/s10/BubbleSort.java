/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s10;

/**
 * Represents an integer array and provides Bubble Sort methods.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 10/08/2026
 */
public class BubbleSort {

    private int[] array;

    /**
     * Creates an array with the given size.
     *
     * @param size size of array
     */
    public BubbleSort(int size) {
        // Create integer array
        array = new int[size];
    }

    /**
     * Gets the number of elements in the array.
     *
     * @return length of array
     */
    public int getLength() {
        return array.length;
    }

    /**
     * Sets value at a specified index.
     *
     * @param index position of element
     * @param value new value
     */
    public void setValue(int index, int value) {
        array[index] = value;
    }

    /**
     * Sorts array in ascending order using Bubble Sort.
     */
    public void sortAscending() {
        // Repeat passes through the array
        for (int i = 0; i < array.length - 1; i++) {

            // Compare adjacent elements in the unsorted part
            for (int j = 0; j < array.length - i - 1; j++) {

                // Swap if left element is greater
                if (array[j] > array[j + 1]) {
                    // Store current element temporarily
                    int temp = array[j];

                    // Move right element to left position
                    array[j] = array[j + 1];

                    // Move temp value to right position
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts array in descending order using Bubble Sort.
     */
    public void sortDescending() {
        // Repeat passes through the array
        for (int i = 0; i < array.length - 1; i++) {

            // Compare adjacent elements in the unsorted part
            for (int j = 0; j < array.length - i - 1; j++) {

                // Swap if left element is smaller
                if (array[j] < array[j + 1]) {
                    // Store current element temporarily
                    int temp = array[j];

                    // Move right element to left position
                    array[j] = array[j + 1];

                    // Move temp value to right position
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Displays all elements of the array.
     *
     * @param separator separator between elements
     */
    public void displayArray(String separator) {
        // Traverse all elements in array
        for (int i = 0; i < array.length; i++) {
            System.out.print("[" + array[i] + "]");

            // Display separator except after the last element
            if (i < array.length - 1) {
                System.out.print(separator);
            }
        }

        System.out.println();
    }
}
