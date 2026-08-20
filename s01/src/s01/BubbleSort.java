package s01;

import java.util.Random;

/**
 * Stores an integer array and sorts it using Bubble Sort.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class BubbleSort {

    private final int[] array;
    private final Random random;

    /**
     * Creates an integer array with the given size.
     *
     * @param size size of the array
     */
    public BubbleSort(int size) {
        array = new int[size];
        random = new Random();
    }

    /**
     * Generates random values for all elements of the array.
     */
    public void generateArray() {
        // Generate each element from 0 to array size - 1
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(array.length);
        }
    }

    /**
     * Sorts the array in ascending order using Bubble Sort.
     */
    public void sort() {
        // Each pass moves the largest unsorted element to the end
        for (int i = 0; i < array.length - 1; i++) {

            // Compare adjacent elements in the unsorted part
            for (int j = 0; j < array.length - i - 1; j++) {

                // Swap two elements when they are in the wrong order
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Displays all elements of the array.
     */
    public void displayArray() {
        System.out.print("[");

        // Display each element with a comma separator
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);

            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
