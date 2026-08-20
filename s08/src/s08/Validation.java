/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s08;

import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * Provides functions to validate phone number, email and date.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 08/10/2026
 */
public class Validation {

    /**
     * Checks phone number format.
     *
     * @param phone Phone number
     * @return Error message or empty string if valid
     */
    public String checkPhone(String phone) {
        // Check if phone contains only numbers// 10-11 (extension: - 3 digits 02923711722-223
        if (!phone.matches("0[0-9]{9,10}(-[0-9]{3})?")) {
            // Return error when phone contains other characters
            return "Phone number must be number contant 10 or 11 digit and can contant extension with format -xxx up to 3 digit";
        }
        // Return empty string when phone is valid
        return "";
    }

    /**
     * Checks email format.
     *
     * @param email Email address
     * @return Error message or empty string if valid
     */
    public String checkEmail(String email) {
        // Simple regex checks characters before and after @
        String regex = ".+@.+";

        // Check if email does not match required format
        if (!email.matches(regex)) {
            // Return error when email is invalid
            return "Email must be correct format";
        }

        // Return empty string when email is valid
        return "";
    }

    /**
     * Checks date format dd/mm/yyyy.
     *
     * @param date Date string
     * @return Error message or empty string if valid
     */
    public String checkDate(String date) {
        // Create formatter with required date format
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

        // Do not allow Java to correct invalid dates automatically
        dateFormat.setLenient(false);

        try {
            // Try to convert input string into date
            dateFormat.parse(date);

            // Return empty string when date is valid
            return "";

        } catch (ParseException e) {
            // Return error when date format is invalid
            return "Date to correct format(dd/MM/yyyy)";
        }
    }
}
