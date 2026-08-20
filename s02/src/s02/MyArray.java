package s02;

/**
 * S02 - Delete duplicate elements in an array.
 * 
 * Stores an integer array and removes duplicate elements.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class MyArray {

    // Stores the elements of the array.
    private int[] array;

    // Stores the number of elements currently used in the array.
    private int size;

    /**
     * Creates an integer array with the given size.
     *
     * @param size size of the array
     */
    public MyArray(int size) {
        array = new int[size];
        this.size = size;
    }

    /**
     * Inputs all elements of the array.
     *
     * @param validation validation object used to input integer values
     */
    public void inputArray(Validation validation) {
        // Input each element according to its index.
        for (int i = 0; i < size; i++) {
            array[i] = validation.inputInt(
                    "Element[" + i + "] = ");
        }
    }

    /**
     * Removes duplicate elements while keeping their first occurrence.
     *
     * The method removes elements directly from the original array without
     * creating a temporary array.
     */
    public void removeDuplicates() {

        // Check each element against the elements before it.
        for (int i = 0; i < size; i++) {
            boolean duplicate = false;

            // Compare the current element with previous elements.
            for (int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    duplicate = true;
                    break;
                }
            }

            // Remove the current element when a duplicate is found.
            if (duplicate) {

                // Shift all following elements one position to the left.
                for (int j = i; j < size - 1; j++) {
                    array[j] = array[j + 1];
                }

                // Reduce the number of valid elements after removal.
                size--;

                // Check the new element moved to the current position.
                i--;
            }
        }
    }

    /**
     * Displays all elements of the array.
     */
    public void displayArray() {
        // Display only the valid elements in the array.
        for (int i = 0; i < size; i++) {
            System.out.print(array[i]);

            // Print a space if the current element is not the last element.
            if (i < size - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }
}
