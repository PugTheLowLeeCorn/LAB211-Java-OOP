/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s10;

/**
 * Program to sort an integer array using Bubble Sort.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 10/08/2026
 */
public class S10 {

    /**
     * Main method controls the program menu and flow.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Create Validation object
        Validation validation = new Validation();

        // Array has not been created at the beginning
        BubbleSort bubbleSort = null;

        // Variable stores user's choice
        int choice;

        // Repeat menu until user chooses Exit
        do {
            System.out.println("========= Bubble Sort Program =========");
            System.out.println("1. Input Element");
            System.out.println("2. Sort Ascending");
            System.out.println("3. Sort Descending");
            System.out.println("4. Exit");

            // Input menu choice from 1 to 4
            choice = validation.inputInRange("Please choose one option: ", 1, 4);

            // Perform function based on user's choice
            switch (choice) {
                case 1:
                    System.out.println("----- Input Element -----");

                    // Input valid array size
                    int size = validation.inputPositiveInt("Input length of array: ");

                    // Create BubbleSort object with entered size
                    bubbleSort = new BubbleSort(size);

                    // Input each array element
                    for (int i = 0; i < bubbleSort.getLength(); i++) {
                        int value = validation.inputInt("Enter number " + (i + 1) + ": ");

                        // Store value at current position
                        bubbleSort.setValue(i, value);
                    }
                    break;

                case 2:
                    // Check array before sorting
                    if (bubbleSort == null) {
                        System.out.println("Please input the array first.");
                    } else {
                        // Sort array in ascending order
                        bubbleSort.sortAscending();

                        System.out.println("----- Ascending -----");
                        bubbleSort.displayArray("->");
                    }
                    break;

                case 3:
                    // Check array before sorting
                    if (bubbleSort == null) {
                        System.out.println("Please input the array first.");
                    } else {
                        // Sort array in descending order
                        bubbleSort.sortDescending();

                        System.out.println("----- Descending -----");
                        bubbleSort.displayArray("<-");
                    }
                    break;

                case 4:
                    System.out.println("Exit program.");
                    break;
            }

        } while (choice != 4);
    }
}
