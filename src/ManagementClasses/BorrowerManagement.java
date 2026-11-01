/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManagementClasses;

import DomainClasses.BorrowerDetails;
import DataStorageClasses.*;

import java.util.HashMap;
import java.util.ArrayList;

/**
 *
 * @author Mohammad Dimalanta
 */
public class BorrowerManagement {
    
    public static HashMap<Integer, BorrowerDetails> borrowersContainer;
    public static FileAccountRepository accountDeclarations;
    public static IdGenerator idGeneratorDeclaration;
    
    public BorrowerManagement () {
        borrowersContainer = new HashMap<>();
        accountDeclarations = new FileAccountRepository();
        idGeneratorDeclaration = new IdGenerator();
        
        borrowersContainer.putAll(accountDeclarations.loadBorrowers());
    }
   
    public void createBorrowerAccount( 
        String borrowerName_temp, 
        int borrowerAge_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {
        
        int borrowerID_temp = idGeneratorDeclaration.newIdGeneratorBorrower();
        
        BorrowerDetails newBorrower = new BorrowerDetails(
            borrowerID_temp, 
            borrowerName_temp, 
            borrowerAge_temp, 
            borrowerGender_temp, 
            borrowerAddress_temp, 
            borrowerPhoneNo_temp,
            borrowerEmailAddress_temp);
        
        borrowersContainer.put(borrowerID_temp, newBorrower);
    }
    
    private boolean isInsideContainer(int borrowerID_temp) {
        if (borrowersContainer.containsKey(borrowerID_temp)) return true;
        else return false;
    }
    
    public BorrowerDetails findBorrowerByID(int borrowerID_temp) {
        if (isInsideContainer(borrowerID_temp)) {
            return borrowersContainer.get(borrowerID_temp);
        }
        else return null;
    }
    
    public ArrayList<BorrowerDetails> findBorrowerByName(String borrowerName_temp) {
        ArrayList<BorrowerDetails> listOfBorrowers = new ArrayList<>();
        
        for (BorrowerDetails borrower : borrowersContainer.values()) {
            String borrowerName = borrower.getBorrowerName();
            
            if (borrowerName.equalsIgnoreCase(borrowerName_temp)) {
                listOfBorrowers.add(borrower);
            }
        }
        
        if (listOfBorrowers.size() == 0) return null;
        else return listOfBorrowers;
    }
    
    public void updateBorrowerDetails(
        int borrowerID_temp,    
        String borrowerName_temp, 
        int borrowerAge_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {
    
        if (!isInsideContainer(borrowerID_temp)) {
            // Notification Alert --- //
        }
        
        BorrowerDetails borrower = borrowersContainer.get(borrowerID_temp);
        
        borrower.setBorrowerName(borrowerName_temp);
        borrower.setBorrowerAge(borrowerAge_temp);
    }
    
}
