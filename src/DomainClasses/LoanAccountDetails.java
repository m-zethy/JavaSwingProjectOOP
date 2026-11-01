/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DomainClasses;

import java.time.LocalDate;

/**
 *
 * @author joshuay.basan
 */

public class LoanAccountDetails {

    private int loanAccountID = 0;
    private int loanAccountBorrowerID = 0;
    private String loanAccountBorrowerName = "";
    private double loanAccountPrincipalAmount = 0.0;
    private String loanAccountInterestType = "";
    private double loanAccountInterestRate = 0.0;
    private double loanAccountTimeNumber = 0.0;
    private String loanAccountTimeType = "";
    private String loanAccountPaymentType = "";
    private LocalDate loanAccountDateOfStart;
    private String loanAccountLoanStatus = "";

    public LoanAccountDetails(
        int loanAccountID_temp,
        int loanAccountBorrowerID_temp,
        String loanAccountBorrowerName_temp,
        double loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        double loanAccountInterestRate_temp,
        double loanAccountTimeNumber_temp,
        String loanAccountTimeType_temp,
        String loanAccountPaymentType_temp,
        LocalDate loanAccountDateOfStart_temp,
        String loanAccountLoanStatus_temp) {

        loanAccountID = loanAccountID_temp;
        loanAccountBorrowerID = loanAccountBorrowerID_temp;
        loanAccountBorrowerName = loanAccountBorrowerName_temp;
        loanAccountPrincipalAmount = loanAccountPrincipalAmount_temp;
        loanAccountInterestType = loanAccountInterestType_temp;
        loanAccountInterestRate = loanAccountInterestRate_temp;
        loanAccountTimeNumber = loanAccountTimeNumber_temp;
        loanAccountTimeType = loanAccountTimeType_temp;
        loanAccountPaymentType = loanAccountPaymentType_temp;
        loanAccountDateOfStart = loanAccountDateOfStart_temp;
        loanAccountLoanStatus = loanAccountLoanStatus_temp;
    }

    // Loan Account ID
    public int getLoanAccountID() {
        return loanAccountID;
    }

    // Borrower ID
    public int getLoanAccountBorrowerID() {
        return loanAccountBorrowerID;
    }

    // Borrower Name
    public String getLoanAccountBorrowerName() {
        return loanAccountBorrowerName;
    }

    // Principal Amount
    public double getLoanAccountPrincipalAmount() {
        return loanAccountPrincipalAmount;
    }

    // Interest Type
    public String getLoanAccountInterestType() {
        return loanAccountInterestType;
    }

    // Interest Rate
    public double getLoanAccountInterestRate() {
        return loanAccountInterestRate;
    }

    // Time Number
    public double getLoanAccountTimeNumber() {
        return loanAccountTimeNumber;
    }

    // Time Type
    public String getLoanAccountTimeType() {
        return loanAccountTimeType;
    }

    // Payment Type
    public String getLoanAccountPaymentType() {
        return loanAccountPaymentType;
    }

    // Date of Start
    public LocalDate getLoanAccountDateOfStart() {
        return loanAccountDateOfStart;
    }

    // Loan Status
    public String getLoanAccountLoanStatus() {
        return loanAccountLoanStatus;
    }

    public void setLoanAccountLoanStatus(String loanAccountLoanStatus) {
        this.loanAccountLoanStatus = loanAccountLoanStatus;
    }
}
