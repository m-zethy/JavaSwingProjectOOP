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
            ;p[kokjjuig]
            return new HashMap<Integer, BorrowerDetails>();
        }
    }


    // ==========================================
    // LOAN ACCOUNT FILE OPERATIONS
    // ==========================================

    // Save loan accounts
    public void saveLoanAccounts(ArrayList<LoanAccountDetails> loanAccounts) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(loanAccountFile))) {

            output.writeObject(loanAccounts);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load loan accounts
    @SuppressWarnings("unchecked")
    public ArrayList<LoanAccountDetails> loadLoanAccounts() {

        File file = new File(loanAccountFile);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (ArrayList<LoanAccountDetails>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }


    // ==========================================
    // UPDATE LOAN ACCOUNT
    // ==========================================

    public boolean updateLoanAccount(
            ArrayList<LoanAccountDetails> loanAccounts,
            LoanAccountDetails updatedAccount) {

        for (int i = 0; i < loanAccounts.size(); i++) {

            if (loanAccounts.get(i).getLoanAccountID()
                    == updatedAccount.getLoanAccountID()) {

                loanAccounts.set(i, updatedAccount);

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
            ArrayList<LoanAccountDetails> loanAccounts,
            int loanAccountID) {

        boolean removed = loanAccounts.removeIf(
                account -> account.getLoanAccountID() == loanAccountID
        );

        if (removed) {
            saveLoanAccounts(loanAccounts);
        }

        return removed;
    }

}

