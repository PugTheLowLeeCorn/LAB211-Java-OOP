    /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s12;

import java.util.Comparator;

/**
 * Compares students by name.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 11/08/2026
 */
public class StudentComparator implements Comparator<Student> {

    /**
     * Compares two students by name from A to Z.
     *
     * @param student1 first student
     * @param student2 second student
     * @return comparison result
     */
    @Override
    public int compare(Student student1, Student student2) {
        // Compare two student names
        return student1.getName().compareToIgnoreCase(student2.getName());
    }
}