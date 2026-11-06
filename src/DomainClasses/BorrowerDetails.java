
package DomainClasses;

import java.time.LocalDate;
import java.io.Serializable;

public class BorrowerDetails implements Serializable {

    // Matches the serialVersionUID of your original class
    private static final long serialVersionUID = 3082916887681801642L;

    private int borrowerID = 0;
    private String borrowerName = "";
    private int borrowerAge = 0;
    private char borrowerGender = ' ';
    private String borrowerAddress = "";
    private String borrowerPhoneNo = "";
    private String borrowerEmailAddress = "";
    private String borrowerStatus = "";
    private LocalDate borrowerDateOfCreation;

    public BorrowerDetails(
        int borrowerID_temp,
        String borrowerName_temp,
        int borrowerAge_temp,
        char borrowerGender_temp,
        String borrowerAddress_temp,
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp,
        String borrowerStatus_temp,
        LocalDate borrowerDateOfCreation_temp) {

        validateBorrowerID(borrowerID_temp);
        validateBorrowerName(borrowerName_temp);
        validateBorrowerAge(borrowerAge_temp);
        validateBorrowerGender(borrowerGender_temp);
        validateBorrowerAddress(borrowerAddress_temp);
        validateBorrowerPhoneNo(borrowerPhoneNo_temp);
        validateBorrowerEmailAddress(borrowerEmailAddress_temp);
        validateBorrowerStatus(borrowerStatus_temp);
        validateBorrowerDate(borrowerDateOfCreation_temp);

        borrowerID = borrowerID_temp;
        borrowerName = borrowerName_temp.trim();
        borrowerAge = borrowerAge_temp;
        borrowerGender = Character.toUpperCase(borrowerGender_temp);
        borrowerAddress = borrowerAddress_temp.trim();
        borrowerPhoneNo = borrowerPhoneNo_temp.trim();
        borrowerEmailAddress = borrowerEmailAddress_temp.trim();
        borrowerStatus = borrowerStatus_temp.trim();
        borrowerDateOfCreation = borrowerDateOfCreation_temp;
    }

    // Validation methods

    private void validateBorrowerID(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                "Borrower ID must be greater than zero."
            );
        }
    }

    private void validateBorrowerName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Borrower name cannot be empty."
            );
        }
    }

    private void validateBorrowerAge(int age) {
        if (age < 18 || age > 120) {
            throw new IllegalArgumentException(
                "Borrower must be between 18 and 120 years old."
            );
        }
    }

    private void validateBorrowerGender(char gender) {
        char normalizedGender = Character.toUpperCase(gender);

        if (normalizedGender != 'M' && normalizedGender != 'F') {
            throw new IllegalArgumentException(
                "Invalid borrower gender."
            );
        }
    }

    private void validateBorrowerAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Borrower address cannot be empty."
            );
        }
    }

    private void validateBorrowerPhoneNo(String phoneNo) {
        if (phoneNo == null || phoneNo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Phone number cannot be empty."
            );
        }

        String normalizedPhone = phoneNo.trim();

        if (!normalizedPhone.matches("[0-9+()\\-\\s]+")) {
            throw new IllegalArgumentException(
                "Phone number contains invalid characters."
            );
        }

        String digitsOnly = normalizedPhone.replaceAll("\\D", "");

        if (digitsOnly.length() < 7 || digitsOnly.length() > 15) {
            throw new IllegalArgumentException(
                "Phone number must contain 7 to 15 digits."
            );
        }
    }

    private void validateBorrowerEmailAddress(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Email address cannot be empty."
            );
        }

        String normalizedEmail = email.trim();

        if (!normalizedEmail.matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {
            throw new IllegalArgumentException(
                "Please enter a valid email address."
            );
        }
    }

    private void validateBorrowerStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Borrower status cannot be empty."
            );
        }
    }

    private void validateBorrowerDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException(
                "Borrower creation date cannot be null."
            );
        }

        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                "Borrower creation date cannot be in the future."
            );
        }
    }

    // Getters

    public int getBorrowerID() {
        return borrowerID;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public int getBorrowerAge() {
        return borrowerAge;
    }

    public char getBorrowerGender() {
        return borrowerGender;
    }

    public String getBorrowerAddress() {
        return borrowerAddress;
    }

    public String getBorrowerPhoneNo() {
        return borrowerPhoneNo;
    }

    public String getBorrowerEmailAddress() {
        return borrowerEmailAddress;
    }

    public String getBorrowerStatus() {
        return borrowerStatus;
    }

    public LocalDate getBorrowerDateOfCreation() {
        return borrowerDateOfCreation;
    }

    // Setters with validation

    public void setBorrowerName(String newBorrowerName) {
        validateBorrowerName(newBorrowerName);
        borrowerName = newBorrowerName.trim();
    }

    public void setBorrowerAge(int newBorrowerAge) {
        validateBorrowerAge(newBorrowerAge);
        borrowerAge = newBorrowerAge;
    }

    public void setBorrowerGender(char newBorrowerGender) {
        validateBorrowerGender(newBorrowerGender);
        borrowerGender = Character.toUpperCase(newBorrowerGender);
    }

    public void setBorrowerAddress(String newBorrowerAddress) {
        validateBorrowerAddress(newBorrowerAddress);
        borrowerAddress = newBorrowerAddress.trim();
    }

    public void setBorrowerPhoneNo(String newBorrowerPhoneNo) {
        validateBorrowerPhoneNo(newBorrowerPhoneNo);
        borrowerPhoneNo = newBorrowerPhoneNo.trim();
    }

    public void setBorrowerEmailAddress(String newBorrowerEmailAddress) {
        validateBorrowerEmailAddress(newBorrowerEmailAddress);
        borrowerEmailAddress = newBorrowerEmailAddress.trim();
    }

    public void setBorrowerStatus(String newBorrowerStatus) {
        validateBorrowerStatus(newBorrowerStatus);
        borrowerStatus = newBorrowerStatus.trim();
    }
}
