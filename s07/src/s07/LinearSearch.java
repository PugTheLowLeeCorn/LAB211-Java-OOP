/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s07;

/**
 * Provides the Linear Search algorithm for searching a value in MyArray.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 10/08/2026
 */
public class LinearSearch {

    /**
     * Searches a value in MyArray using Linear Search.
     *
     * @param myArray array object to search
     * @param searchValue value to search
     * @return index of search value or -1 if not found
     */
    public int search(MyArray myArray, int searchValue) {
        // Traverse array from first index to last index
        for (int i = 0; i < myArray.getLength(); i++) {
            // Compare current value with search value
            if (myArray.getValue(i) == searchValue) {
                // Return current index when value is found
                return i;
            }
        }

        // Return -1 when value is not found
        return -1;
    }
}
