/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DomainClasses;

/**
 *
 * @author joshuay.basan
 */

public class PaymentDetails {

    private int paymentID = 0;
    private String paymentTitle = "";
    private int paymentBorrowerID = 0;
    private String paymentBorrowerName = "";
    private int paymentCounterPerLoanAccount = 0;
    private double paymentAmount = 0.0;
    private String paymentDate = "";
    private String paymentMethod = "";

    // Constructor
    public PaymentDetails(
        int paymentID_temp,
        String paymentTitle_temp,
        int paymentBorrowerID_temp,
        String paymentBorrowerName_temp,
        int paymentCounterPerLoanAccount_temp,
        double paymentAmount_temp,
        String paymentDate_temp,
        String paymentMethod_temp) {

        paymentID = paymentID_temp;
        paymentTitle = paymentTitle_temp;
        paymentBorrowerID = paymentBorrowerID_temp;
        paymentBorrowerName = paymentBorrowerName_temp;
        paymentCounterPerLoanAccount = paymentCounterPerLoanAccount_temp;
        paymentAmount = paymentAmount_temp;
        paymentDate = paymentDate_temp;
        paymentMethod = paymentMethod_temp;
    }

    // Payment ID
    public int getPaymentID() {
        return paymentID;
    }

    // Payment Title
    public String getPaymentTitle() {
        return paymentTitle;
    }

    // Borrower ID
    public int getPaymentBorrowerID() {
        return paymentBorrowerID;
    }

    // Borrower Name
    public String getPaymentBorrowerName() {
        return paymentBorrowerName;
    }

    // Counter Per Loan Account
    public int getPaymentCounterPerLoanAccount() {
        return paymentCounterPerLoanAccount;
    }

    // Payment Amount
    public double getPaymentAmount() {
        return paymentAmount;
    }

    // Payment Date
    public String getPaymentDate() {
        return paymentDate;
    }

    // Payment Method
    public String getPaymentMethod() {
        return paymentMethod;
    }
}
