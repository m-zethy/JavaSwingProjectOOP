/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManagementClasses;

import DomainClasses.LoanAccountDetails;
import DataStorageClasses.*;

import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDate;

/**
 *
 * @author Mohammad Dimalanta
 */
public class LoanAccountManagement {
    
    public static HashMap<Integer, LoanAccountDetails> loanAccountsContainer;
    public static FileAccountRepository accountDeclarations;
    public static IdGenerator idGeneratorDeclaration;
    
    public LoanAccountManagement () {
        loanAccountsContainer = new HashMap<>();
        accountDeclarations = new FileAccountRepository();
        idGeneratorDeclaration = new IdGenerator();
        
        loanAccountsContainer.putAll(accountDeclarations.loadLoanAccounts());
    }
    
    public void createLoanAccount(
        int loanAccountBorrowerID_temp,
        String loanAccountBorrowerName_temp,
        double loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        double loanAccountInterestRate_temp,
        double loanAccountTimeNumber_temp,
        String loanAccountTimeType_temp,
        String loanAccountPaymentType_temp,
        String loanAccountLoanStatus_temp) {
        
        int loanAccountID_temp = idGeneratorDeclaration.newIdGeneratorLoanAccount();
        LocalDate loanAccountDateOfStart_temp = LocalDate.now();
        
        LoanAccountDetails newLoanAccount = new LoanAccountDetails(
            loanAccountID_temp,
            loanAccountBorrowerID_temp,
            loanAccountBorrowerName_temp,
            loanAccountPrincipalAmount_temp,
            loanAccountInterestType_temp,
            loanAccountInterestRate_temp,
            loanAccountTimeNumber_temp,
            loanAccountTimeType_temp,
            loanAccountPaymentType_temp,
            loanAccountDateOfStart_temp,
            loanAccountLoanStatus_temp);
        
        loanAccountsContainer.put(loanAccountID_temp, newLoanAccount);
    }
    
    public LoanAccountDetails getLoanAccountByID(int loanAccountID_temp) {
        if (loanAccountsContainer.containsKey(loanAccountID_temp)) {
            return loanAccountsContainer.get(loanAccountID_temp);
        }
        else return null;
    }
    
    public ArrayList<LoanAccountDetails> getLoanAccountByBorrowerID(int loanAccountBorrowerID_temp) {
        ArrayList<LoanAccountDetails> listOfLoanAccounts = new ArrayList<>();
        
        for (LoanAccountDetails loanAccount : loanAccountsContainer.values()) {
            int loanAccountBorrowerID = loanAccount.getLoanAccountBorrowerID();
            
            if (loanAccountBorrowerID == loanAccountBorrowerID_temp) {
                listOfLoanAccounts.add(loanAccount);
            }
        }
        
        if (listOfLoanAccounts.isEmpty()) return null;
        else return listOfLoanAccounts;
    }
    
    public void deleteLoanAccountDetails(int loanAccountID_temp) {
        if (!loanAccountsContainer.containsKey(loanAccountID_temp)) {} {
            // Notification Alert --- //
        }
        
        LoanAccountDetails loanAccount = loanAccountsContainer.get(loanAccountID_temp);
        loanAccount = null;
        
        loanAccountsContainer.remove(loanAccountID_temp);
    }

    public void changeLoanAccountStatus(int loanAccountID_temp, String newLoanAccountStatus) {
        if (!loanAccountsContainer.containsKey(loanAccountID_temp)) {} {
            // Notification Alert --- //
        }
        
        LoanAccountDetails loanAccount = loanAccountsContainer.get(loanAccountID_temp);
        loanAccount.setLoanAccountLoanStatus(newLoanAccountStatus);
    }
    
}
