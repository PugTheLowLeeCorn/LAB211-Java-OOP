package s01;

/**
 * Runs the Bubble Sort program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class S01 {

    /**
     * Starts the program, creates an array, sorts it and displays the result.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Validation validation = new Validation();

        // Input the array size from the user
        int size = validation.inputArraySize("Enter number of array: ");

        // Create an array and generate random values
        BubbleSort bubbleSort = new BubbleSort(size);
        bubbleSort.generateArray();

        System.out.print("Unsorted array: ");
        bubbleSort.displayArray();

        // Sort the array in ascending order
        bubbleSort.sort();

        //Print sorted array
        System.out.print("Sorted array: ");
        bubbleSort.displayArray();
    }
}
