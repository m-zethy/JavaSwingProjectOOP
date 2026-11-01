/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManagementClasses;

/**
 *
 * @author Mohammad Dimalanta
 */
public class LoanCalculator {
    
    public double calculateSimpleInterest(double principalAmount, double annualInterestRate_Decimal, double numberOfYears) {
        return principalAmount * annualInterestRate_Decimal * numberOfYears;
    }
    
    public double calculateSimpleInterestFV(double principalAmount, double annualInterestRate_Decimal, double numberOfYears) {
        double calculatedInterest = calculateSimpleInterest(principalAmount, annualInterestRate_Decimal, numberOfYears);
        
        return principalAmount + calculatedInterest;
    }
    
    public double calculateCompoundInterest(double principalAmount, double annualInterestRate_Decimal, double numberOfYears) {
        double calculatedFutureValue = calculateCompoundInterestFV(principalAmount, annualInterestRate_Decimal, numberOfYears);
        
        return calculatedFutureValue - principalAmount;
    }
    
    public double calculateCompoundInterestFV(double principalAmount, double annualInterestRate_Decimal, double numberOfYears) {
        double numberOfTimesCoumpoundedPerYear = 4.0;
        double futureValue = principalAmount * (Math.pow(1 + annualInterestRate_Decimal / numberOfTimesCoumpoundedPerYear, numberOfTimesCoumpoundedPerYear * numberOfYears));
    
        return futureValue;
    }
    
    public double calculateMonthlyInstallments(double futureValue, double numberOfYears) {
        double numberOfMonths = numberOfYears * 12;
        
        return futureValue / numberOfMonths;
    }
    
}
