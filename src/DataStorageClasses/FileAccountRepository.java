/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStorageClasses;

import DomainClasses.*;
import java.io.*;
import java.nio.file.*;
import java.util.HashMap;

public class FileAccountRepository {

    private final String borrowerFile = "data/borrowers.dat";
    private final String loanAccountFile = "data/loanAccounts.dat";

    // Constructor
    public FileAccountRepository() {
        try {
            Files.createDirectories(Paths.get("data"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==========================================
    // BORROWER FILE OPERATIONS
    // ==========================================

    // Save borrowers
    public void saveBorrowers(HashMap<Integer, BorrowerDetails> borrowers) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(borrowerFile))) {

            output.writeObject(borrowers);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load borrowers
    @SuppressWarnings("unchecked")
    public HashMap<Integer, BorrowerDetails> loadBorrowers() {

        File file = new File(borrowerFile);

        if (!file.exists()) {
            return new HashMap<Integer, BorrowerDetails>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (HashMap<Integer, BorrowerDetails>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<Integer, BorrowerDetails>();
        }
    }


    // ==========================================
    // LOAN ACCOUNT FILE OPERATIONS
    // ==========================================

    // Save loan accounts
    public void saveLoanAccounts(HashMap<Integer, LoanAccountDetails> loanAccounts) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(loanAccountFile))) {

            output.writeObject(loanAccounts);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load loan accounts
    @SuppressWarnings("unchecked")
    public HashMap<Integer, LoanAccountDetails> loadLoanAccounts() {

        File file = new File(loanAccountFile);

        if (!file.exists()) {
            return new HashMap<Integer, LoanAccountDetails>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (HashMap<Integer, LoanAccountDetails>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<Integer, LoanAccountDetails>();
        }
    }


    // ==========================================
    // UPDATE LOAN ACCOUNT
    // ==========================================

    public boolean updateLoanAccount(
            HashMap<Integer, LoanAccountDetails> loanAccounts,
            LoanAccountDetails updatedAccount) {

        for (int i = 0; i < loanAccounts.size(); i++) {

            if (loanAccounts.get(i).getLoanAccountID()
                    == updatedAccount.getLoanAccountID()) {

                loanAccounts.put(i, updatedAccount);

                saveLoanAccounts(loanAccounts);

                return true;
            }
        }

        return false;
    }


    // ==========================================
    // DELETE LOAN ACCOUNT
    // ==========================================

    public boolean deleteLoanAccount(
            HashMap<Integer, LoanAccountDetails> loanAccounts,
            int loanAccountID) {

        

        return false;
    }

}

