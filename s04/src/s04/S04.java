package s04;

/**
 * Runs the Binary Search program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class S04 {

    /**
     * Starts the program, creates an array and searches for a value.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Validation validation = new Validation();

        // Input the array size and the value to search
        int size = validation.inputArraySize("Enter number of array: ");
        int searchValue = validation.inputInt("Enter search value: ");

        // Create the array and generate random values
        BinarySearch binarySearch = new BinarySearch(size);
        binarySearch.generateArray();

        // Sort the array before performing Binary Search
        binarySearch.sortArray();

        System.out.print("Sorted array: ");
        binarySearch.displayArray();

        // Search for the value and get its index
        int index = binarySearch.search(searchValue);

        // Display the search result
        if (index != -1) {
            System.out.println("Found " + searchValue
                    + " at index: " + index);
        } else {
            System.out.println(searchValue + " is not found.");
        }
    }
}
