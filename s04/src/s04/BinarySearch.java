package s04;

import java.util.Random;

/**
 * Stores an integer array and performs Binary Search.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class BinarySearch {

    private final int[] array;
    private final Random random;

    /**
     * Creates an integer array with the given size.
     *
     * @param size size of the array
     */
    public BinarySearch(int size) {
        // Create an integer array with the given size
        array = new int[size];
        // Create a Random object to generate random values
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
    public void sortArray() {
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
     * Searches for a value in the sorted array using Binary Search.
     *
     * @param searchValue value to search
     * @return index of the value if found, otherwise -1
     */
    public int search(int searchValue) {
        int left = 0;
        int right = array.length - 1;

        // Continue while the searching range still contains elements
        while (left <= right) {

            // Get the middle index of the current searching range
            int mid = (left + right) / 2;

            // Return the index when the value is found
            if (array[mid] == searchValue) {
                return mid;
            }

            // Search the right half when the middle value is smaller
            if (array[mid] < searchValue) {
                left = mid + 1;
            } else {
                // Search the left half when the middle value minfhis greater
                right = mid - 1;
            }
        }

        // Return -1 when the searching range becomes empty
        return -1;
    }

    /**
     * Displays all elements of the array.
     */
    public void displayArray() {
        System.out.print("[");

        // Display each element separated by a comma
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);

            // Print a comma if the current element is not the last element
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
