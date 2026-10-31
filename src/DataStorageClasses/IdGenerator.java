/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStorageClasses;

import java.io.*;
import java.nio.file.*;

public class IdGenerator {
    
    private final String idGeneratorBorrower = "data/idGenerator/borrowerID.dat";
    private final String idGeneratorLoanAccount = "data/idGenerator/loanAccountID.dat";
    
    private int idGeneratorBorrowerCounter = 0;
    private int idGeneratorLoanAccountCounter = 0;
    
    public IdGenerator() {
        try {
            Files.createDirectories(Path.of("data/idGenerator"));
            
            getIdGeneratorBorrowerCounts();
            getIdGeneratorLoanAccountCounts();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void getIdGeneratorBorrowerCounts() {
        File file = new File(idGeneratorBorrower);
        
        if (!file.exists()) {
            idGeneratorBorrowerCounter = 1000;
            return;
        }
        
        try (DataInputStream counter = new DataInputStream(new FileInputStream(idGeneratorBorrower))) {
            idGeneratorBorrowerCounter = counter.readInt();
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void setIdGeneratorBorrowerCounts() {
        try (DataOutputStream writer = new DataOutputStream(new FileOutputStream(idGeneratorBorrower))) {
            writer.writeInt(idGeneratorBorrowerCounter);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void getIdGeneratorLoanAccountCounts() {
        File file = new File(idGeneratorLoanAccount);
        
        if (!file.exists()) {
            idGeneratorLoanAccountCounter = 1000;
            return;
        }
        
        try (DataInputStream counter = new DataInputStream(new FileInputStream(idGeneratorLoanAccount))) {
            idGeneratorLoanAccountCounter = counter.readInt();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void setIdGeneratorLoanAccountCounts() {
        try (DataOutputStream writer = new DataOutputStream(new FileOutputStream(idGeneratorLoanAccount))) {
            writer.writeInt(idGeneratorLoanAccountCounter);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public int newIdGeneratorBorrower() {
        int newCount = idGeneratorBorrowerCounter++;
        setIdGeneratorBorrowerCounts();
        return newCount;
    }
    
    public int newIdGeneratorLoanAccount() {
        int newCount = idGeneratorLoanAccountCounter++;
        setIdGeneratorLoanAccountCounts();
        return newCount;
    }
     
}

