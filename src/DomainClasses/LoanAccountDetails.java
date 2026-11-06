
package DomainClasses;

import ManagementClasses.LoanCalculator;

import java.time.LocalDate;
import java.io.Serializable;

public class LoanAccountDetails implements Serializable {

    private static final long serialVersionUID = 1L;

    // Input Variables
    private int loanAccountID = 0;
    private int loanAccountBorrowerID = 0;
    private String loanAccountBorrowerName = "";
    private double loanAccountPrincipalAmount = 0.0;
    private String loanAccountInterestType = "";
    private double loanAccountInterestRate = 0.0;
    private double loanAccountTimeNumber = 0.0;
    private String loanAccountTimeType = "";
    private LocalDate loanAccountDateOfStart;
    private String loanAccountLoanStatus = "";

    // Output Variables
    private double loanAccountFutureValue = 0.0;
    private int loanAccountNumberOfPayments = 0;
    private int loanAccountNumberOfPaymentsCounter = 0;
    private double loanAccountPartialPayments = 0.0;
    private double loanAccountInterest = 0.0;

    public LoanAccountDetails(
        int loanAccountID_temp,
        int loanAccountBorrowerID_temp,
        String loanAccountBorrowerName_temp,
        double loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        double loanAccountInterestRate_temp,
        double loanAccountTimeNumber_temp,
        String loanAccountTimeType_temp,
        LocalDate loanAccountDateOfStart_temp,
        String loanAccountLoanStatus_temp
    ) {

        // Store input values
        loanAccountID = loanAccountID_temp;
        loanAccountBorrowerID = loanAccountBorrowerID_temp;
        loanAccountBorrowerName = loanAccountBorrowerName_temp;
        loanAccountPrincipalAmount = loanAccountPrincipalAmount_temp;
        loanAccountInterestType = loanAccountInterestType_temp;
        loanAccountInterestRate = loanAccountInterestRate_temp;
        loanAccountTimeNumber = loanAccountTimeNumber_temp;
        loanAccountTimeType = loanAccountTimeType_temp;
        loanAccountDateOfStart = loanAccountDateOfStart_temp;
        loanAccountLoanStatus = loanAccountLoanStatus_temp;

        // Calculator is a local variable.
        // It does not need to be serialized with this object.
        LoanCalculator loanCalculator = new LoanCalculator();

        if (loanAccountInterestType_temp.equalsIgnoreCase("CompoundInterest")) {

            loanAccountFutureValue =
                loanCalculator.calculateCompoundInterestFV(
                    loanAccountPrincipalAmount_temp,
                    loanAccountInterestRate_temp,
                    loanAccountTimeNumber_temp
                );

            loanAccountNumberOfPayments =
                (int) loanAccountTimeNumber_temp * 12;

            loanAccountNumberOfPaymentsCounter++;

            loanAccountPartialPayments =
                loanCalculator.calculateMonthlyInstallments(
                    loanAccountFutureValue,
                    loanAccountTimeNumber_temp
                );

            loanAccountInterest =
                loanCalculator.calculateCompoundInterest(
                    loanAccountPrincipalAmount_temp,
                    loanAccountInterestRate_temp,
                    loanAccountTimeNumber_temp
                );

        } else {

            loanAccountFutureValue =
                loanCalculator.calculateSimpleInterestFV(
                    loanAccountPrincipalAmount_temp,
                    loanAccountInterestRate_temp,
                    loanAccountTimeNumber_temp
                );

            loanAccountNumberOfPayments =
                (int) loanAccountTimeNumber_temp * 12;

            loanAccountNumberOfPaymentsCounter++;

            loanAccountPartialPayments =
                loanCalculator.calculateMonthlyInstallments(
                    loanAccountFutureValue,
                    loanAccountTimeNumber_temp
                );

            loanAccountInterest =
                loanCalculator.calculateSimpleInterest(
                    loanAccountPrincipalAmount_temp,
                    loanAccountInterestRate_temp,
                    loanAccountTimeNumber_temp
                );
        }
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

    // Date of Start
    public LocalDate getLoanAccountDateOfStart() {
        return loanAccountDateOfStart;
    }

    // Loan Status
    public String getLoanAccountLoanStatus() {
        return loanAccountLoanStatus;
    }

    // Future Value
    public double getLoanAccountFutureValue() {
        return loanAccountFutureValue;
    }

    // Number of Payments
    public int getLoanAccountNumberOfPayments() {
        return loanAccountNumberOfPayments;
    }

    // Number of Payments Counter
    public int getLoanAccountNumberOfPaymentsCounter() {
        return loanAccountNumberOfPaymentsCounter;
    }

    // Partial Payments
    public double getLoanAccountPartialPayments() {
        return loanAccountPartialPayments;
    }

    // Interest
    public double getLoanAccountInterest() {
        return loanAccountInterest;
    }

    // Update Loan Status
    public void setLoanAccountLoanStatus(String loanAccountLoanStatus) {
        this.loanAccountLoanStatus = loanAccountLoanStatus;
    }
}
