/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManagementClasses;

import DomainClasses.BorrowerDetails;

/**
 *
 * @author Mohammad Dimalanta
 */
public class BorrowerManagement {
   
    public void createBorrowerAccount(
        int borrowerID_temp, 
        String borrowerName_temp, 
        int borrowerAge_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {
        
        BorrowerDetails newBorrower = new BorrowerDetails(
            borrowerID_temp, 
            borrowerName_temp, 
            borrowerAge_temp, 
            borrowerGender_temp, 
            borrowerAddress_temp, 
            borrowerPhoneNo_temp,
            borrowerEmailAddress_temp);
        
    }
    
    
    
}
