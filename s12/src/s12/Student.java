/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s12;

/**
 * Represents student information.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 11/08/2026
 */
public class Student {

    private String name;
    private float mark;
    private String classes;

    /**
     * Creates an empty Student object.
     */
    public Student() {
    }

    /**
     * Creates a Student object with information.
     *
     * @param name student name
     * @param mark student mark
     * @param classes student class
     */
    public Student(String name, float mark, String classes) {
        this.name = name;
        this.mark = mark;
        this.classes = classes;
    }

    /**
     * Gets student name.
     *
     * @return student name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets student name.
     *
     * @param name student name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets student mark.
     *
     * @return student mark
     */
    public float getMark() {
        return mark;
    }

    /**
     * Sets student mark.
     *
     * @param mark student mark
     */
    public void setMark(float mark) {
        this.mark = mark;
    }

    /**
     * Gets student class.
     *
     * @return student class
     */
    public String getClasses() {
        return classes;
    }

    /**
     * Sets student class.
     *
     * @param classes student class
     */
    public void setClasses(String classes) {
        this.classes = classes;
    }
}
