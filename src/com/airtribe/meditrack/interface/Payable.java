package com.airtribe.meditrack.interfaces;

public interface Payable {
    double calculateTotal(double baseAmount, double taxRate);

    default double calculateTotalWithTax(double baseAmount, double taxRate) {
        return baseAmount + (baseAmount * taxRate);
    }
}
