package DomainClasses;

import java.io.Serializable;
import java.time.LocalDate;

public class PaymentDetails implements Serializable {

    private static final long serialVersionUID = 1L;

    private int paymentID;
    private String paymentTitle;
    private int paymentLoanAccountID;
    private int paymentBorrowerID;
    private String paymentBorrowerName;
    private int paymentCounterPerLoanAccount;
    private double paymentAmount;
    private LocalDate paymentDate;
    private String paymentMethod;

    public PaymentDetails(
        int paymentID_temp,
        String paymentTitle_temp,
        int paymentLoanAccountID_temp,
        int paymentBorrowerID_temp,
        String paymentBorrowerName_temp,
        int paymentCounterPerLoanAccount_temp,
        double paymentAmount_temp,
        LocalDate paymentDate_temp,
        String paymentMethod_temp
    ) {
        paymentID = paymentID_temp;
        paymentTitle = paymentTitle_temp;
        paymentLoanAccountID = paymentLoanAccountID_temp;
        paymentBorrowerID = paymentBorrowerID_temp;
        paymentBorrowerName = paymentBorrowerName_temp;
        paymentCounterPerLoanAccount = paymentCounterPerLoanAccount_temp;
        paymentAmount = paymentAmount_temp;
        paymentDate = paymentDate_temp;
        paymentMethod = paymentMethod_temp;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public String getPaymentTitle() {
        return paymentTitle;
    }

    public int getPaymentLoanAccountID() {
        return paymentLoanAccountID;
    }

    public int getPaymentBorrowerID() {
        return paymentBorrowerID;
    }

    public String getPaymentBorrowerName() {
        return paymentBorrowerName;
    }

    public int getPaymentCounterPerLoanAccount() {
        return paymentCounterPerLoanAccount;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
}