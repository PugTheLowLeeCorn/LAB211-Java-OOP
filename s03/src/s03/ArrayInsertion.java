package s03;

/**
 * S03 - Insert New Element.
 *
 * Manages sorting an array and inserting a new element.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class ArrayInsertion {

    // Stores the validation object used for user input.
    private final Validation validation;

    /**
     * Creates an array insertion manager.
     *
     * @param validation validation object used for user input
     */
    public ArrayInsertion(Validation validation) {
        // Store the validation object received from the caller.
        this.validation = validation;
    }

    /**
     * Runs the array insertion program.
     */
    public void run() {
        System.out.println("===== Insert New Element =====");

        // Input the number of elements in the array.
        int size = validation.inputPositiveInt(
                "Please enter size of array: ");

        // Create an integer array with the required size.
        int[] array = new int[size];

        // Input every element of the original array.
        for (int i = 0; i < array.length; i++) {
            array[i] = validation.inputInt(
                    "Enter element[" + i + "]: ");
        }

        // Sort the original array in ascending order.
        sortArray(array);

        // Display the sorted array.
        System.out.println("The array after sorting:");
        displayArray(array);

        // Input the new value that will be inserted.
        int newValue = validation.inputInt(
                "Please enter new value: ");

        // Insert the new value into the sorted array.
        int[] newArray = insertElement(array, newValue);

        // Display the new sorted array.
        System.out.println("New array:");
        displayArray(newArray);
    }

    /**
     * Sorts an integer array in ascending order using Bubble Sort.
     *
     * @param array array to be sorted
     */
    public void sortArray(int[] array) {

        // Each pass moves the largest unsorted element to the end.
        for (int i = 0; i < array.length - 1; i++) {

            // Compare adjacent elements in the unsorted part.
            for (int j = 0;
                    j < array.length - 1 - i;
                    j++) {

                // Swap two adjacent elements when they are in wrong order.
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Inserts a new value into an already sorted array.
     *
     *
     * @param array sorted array
     * @param newValue value to insert
     * @return new sorted array containing the inserted value
     */
    public int[] insertElement(
            int[] array,
            int newValue) {

        // Create the result array with one additional element.
        int[] newArray = new int[array.length + 1];

        // i reads elements from the original array.
        int i = 0;

        // j stores elements in the new array.
        int j = 0;

        // Tracks whether the new value has already been inserted.
        boolean inserted = false;

        // Traverse the original array and insert the new value when needed.
        while (i < array.length) {

            // Insert before the first element greater than or equal to newValue.
            if (!inserted && array[i] >= newValue) {
                newArray[j] = newValue;
                j++;
                inserted = true;
            }

            // Copy the current element from the original array.
            newArray[j] = array[i];
            i++;
            j++;
        }

        // Insert the new value at the end if it is greater than all elements.
        if (!inserted) {
            newArray[j] = newValue;
        }

        // Return the array that remains sorted after insertion.
        return newArray;
    }

    /**
     * Displays all elements of an integer array.
     *
     * @param array array to display
     */
    public void displayArray(int[] array) {

        // Display each element in the array.
        for (int value : array) {
            System.out.print(value + " ");
        }

        System.out.println();
    }
}
