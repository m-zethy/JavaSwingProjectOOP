package DomainClasses;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.time.LocalDate;

/**
 *
 * @author joshuay.basan
 */
public class BorrowerDetails {
    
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
    
        borrowerID = borrowerID_temp;
        borrowerName = borrowerName_temp;
        borrowerAge = borrowerAge_temp;
        borrowerGender = borrowerGender_temp;
        borrowerAddress = borrowerAddress_temp;
        borrowerPhoneNo = borrowerPhoneNo_temp;
        borrowerEmailAddress = borrowerEmailAddress_temp;
        borrowerStatus = borrowerStatus_temp;
        borrowerDateOfCreation = borrowerDateOfCreation_temp;
    }
    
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
    
    public void setBorrowerName(String newBorrowerName) {
        borrowerName = newBorrowerName;
    }
    
    public void setBorrowerAge(int newBorrowerAge) {
        borrowerAge = newBorrowerAge;
    }
    
    public void setBorrowerGender(char newBorrowerGender) {
        borrowerGender = newBorrowerGender;
    }
    
    public void setBorrowerAddress(String newBorrowerAddress) {
        borrowerAddress = newBorrowerAddress;
    }
    
    public void setBorrowerPhoneNo(String newBorrowerPhoneNo) {
        borrowerPhoneNo = newBorrowerPhoneNo;
    }
    
    public void setBorrowerEmailAddress(String newBorrowerEmailAddress) {
        borrowerEmailAddress = newBorrowerEmailAddress;
    }
    
    public void setBorrowerStatus(String newBorrowerStatus) {
        borrowerStatus = newBorrowerStatus;
    }
    
}
