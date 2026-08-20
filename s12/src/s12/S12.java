/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s12;

/**
 * Program to input, sort and display student information.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 11/08/2026
 */
public class S12 {

    /**
     * Main method controls the program flow.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Create objects used in program
        Validation validation = new Validation();
        StudentManager studentManager = new StudentManager(validation);

        System.out.println("====== Collection Sort Program ======");

        // Input student information
        studentManager.inputStudentInformation();

        // Sort and display students
        studentManager.processStudents();
    }
}