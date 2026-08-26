/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package l02;

/**
 * L02-Main class that contains the entry point of the program.
 *
 * @author Nguyễn Đăng Khoa CE170420
 * @since 15/08/2026
 */
public class L02 {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Create student manager object
        StudentManager manager = new StudentManager();

        // Create menu object and pass the manager1
        Menu menu = new Menu(manager);

        // Start the program
        menu.run();
    }
}
