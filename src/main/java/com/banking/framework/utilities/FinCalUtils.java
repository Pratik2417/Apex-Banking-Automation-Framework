package com.banking.framework.utilities;
public class FinCalUtils {
    public static double calculateEMI(double principal, double annualRate, int tenureMonths) {
        double monthlyRate = (annualRate / 12) / 100;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) / (Math.pow(1 + monthlyRate, tenureMonths) - 1);
    }
    public static double calculateForeclosurePenalty(double remainingPrincipal, double penaltyPercent) {
        return remainingPrincipal * (penaltyPercent / 100);
    }
    public static double calculateLateRepaymentPenalty(double emiAmount, int delayedDays, double dailyRatePercent) {
        return emiAmount * (dailyRatePercent / 100) * delayedDays;
    }
}
