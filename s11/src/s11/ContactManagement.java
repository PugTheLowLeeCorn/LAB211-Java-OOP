package s11;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages contact information and program flow.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class ContactManagement {

    private final List<Contact> contacts;
    private final Validation validation;

    /**
     * Creates contact list and validation object.
     */
    public ContactManagement() {
        // Create list to store contacts
        contacts = new ArrayList<>();

        // Create validation object for user input
        validation = new Validation();
    }

    /**
     * Runs the contact management menu.
     */
    public void run() {
        int choice;

        // Repeat menu until user chooses Exit
        do {
            System.out.println("========= Contact program =========");
            System.out.println("1. Add a Contact");
            System.out.println("2. Display all Contact");
            System.out.println("3. Delete a Contact");
            System.out.println("4. Exit");

            // Input menu choice from 1 to 4
            choice = validation.inputInRange(
                    "Please choose: ", 1, 4);

            // Execute selected function
            switch (choice) {
                case 1:
                    inputContact();
                    break;

                case 2:
                    displayAll(contacts);
                    break;

                case 3:
                    inputDeleteContact();
                    break;

                case 4:
                    System.out.println("Exit program.");
                    break;
            }
        } while (choice != 4);
    }

    /**
     * Inputs contact information and adds a contact.
     */
    private void inputContact() {
        System.out.println("####### Add a Contact #######");

        // Input contact information
        String name = validation.inputString("Enter Name: ");
        String group = validation.inputString("Enter Group: ");
        String address = validation.inputString("Enter Address: ");
        String phone = validation.inputPhone("Enter Phone: ");

        // Create contact with automatically generated ID
        Contact contact = new Contact(
                getNextId(),
                name,
                group,
                address,
                phone);

        // Add contact to contact list
        if (addContact(contacts, contact)) {
            System.out.println("Successful");
        }
    }

    /**
     * Inputs contact ID and deletes the contact.
     */
    private void inputDeleteContact() {
        System.out.println("####### Delete a Contact #######");

        // Input ID of contact to delete
        int id = validation.inputId("Enter ID: ");

        // Search contact by ID
        Contact contact = findContactById(id);

        // Display error when contact is not found
        if (contact == null) {
            System.out.println("No found contact");
            return;
        }

        // Delete contact when it exists
        if (deleteContact(contacts, contact)) {
            System.out.println("Successful");
        }
    }

    /**
     * Gets the next contact ID.
     *
     * @return next contact ID
     */
    private int getNextId() {
        // First contact starts with ID 1
        if (contacts.isEmpty()) {
            return 1;
        }

        // Increase the last contact ID by one
        return contacts.get(contacts.size() - 1).getId() + 1;
    }

    /**
     * Finds a contact by ID.
     *
     * @param id contact ID
     * @return contact if found, otherwise null
     */
    private Contact findContactById(int id) {
        // Search each contact in the list
        for (Contact contact : contacts) {

            // Return contact when ID matches
            if (contact.getId() == id) {
                return contact;
            }
        }

        // Return null when contact is not found
        return null;
    }

    /**
     * Adds a contact to the contact list.
     *
     * @param list contact list
     * @param contact contact information
     * @return true if contact is added
     */
    public boolean addContact(List<Contact> list, Contact contact) {
        // Check list and contact data
        if (list == null || contact == null) {
            return false;
        }

        // Add contact to the list
        list.add(contact);
        return true;
    }

    /**
     * Displays all contacts.
     *
     * @param list contact list
     */
    public void displayAll(List<Contact> list) {
        System.out.println(
                "################################### Display all Contact ###################################");

        // Display table header
        System.out.printf(
                "%-5s %-20s %-15s %-15s %-15s %-20s %-25s%n",
                "ID",
                "Name",
                "First Name",
                "Last Name",
                "Group",
                "Address",
                "Phone");

        // Display each contact in the list
        for (Contact contact : list) {
            System.out.printf(
                    "%-5d %-20s %-15s %-15s %-15s %-20s %-25s%n",
                    contact.getId(),
                    contact.getFullName(),
                    contact.getFirstName(),
                    contact.getLastName(),
                    contact.getGroup(),
                    contact.getAddress(),
                    contact.getPhone());
        }
    }

    /**
     * Deletes a contact from the contact list.
     *
     * @param list contact list
     * @param contact contact to delete
     * @return true if contact is deleted
     */
    public boolean deleteContact(List<Contact> list, Contact contact) {
        // Check list and contact data
        if (list == null || contact == null) {
            return false;
        }

        // Remove contact and return deletion result
        return list.remove(contact);
    }
}