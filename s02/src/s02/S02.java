package s02;

/**
 * S02 - Delete duplicate elements in an array.
 *
 * Stores an integer array and removes duplicate elements.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class S02 {

    /**
     * Starts the program, inputs an array and removes duplicate elements.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Validation validation = new Validation();

        // Input the array size from the user
        int size = validation.inputPositiveInt(
                "Please enter size of array: ");

        MyArray myArray = new MyArray(size);

        // Input all elements of the array
        myArray.inputArray(validation);

        System.out.println("The original array:");
        myArray.displayArray();

        // Remove repeated values from the array
        myArray.removeDuplicates();

        System.out.println("The array after removing duplicate elements:");
        myArray.displayArray();
    }
}
