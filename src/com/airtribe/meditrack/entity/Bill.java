package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Payable;

public class Bill implements Payable {
    private String appointmentId;
    private double baseAmount;
    private double taxRate;
    private double discountRate;
    private BillSummary summary;

    public Bill(String appointmentId, double baseAmount) {
        this(appointmentId, baseAmount, 0.0);
    }

    public Bill(String appointmentId, double baseAmount, double taxRate) {
        this.appointmentId = appointmentId;
        this.baseAmount = baseAmount;
        this.taxRate = taxRate;
        this.discountRate = 0.0;
        recalc();
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public BillSummary getSummary() {
        return summary;
    }

    public void applyDiscount(double discountRate) {
        this.discountRate = discountRate;
        recalc();
    }

    private void recalc() {
        double taxAmount = baseAmount * taxRate;
        double discountAmount = baseAmount * discountRate;
        double finalAmount = baseAmount + taxAmount - discountAmount;
        summary = new BillSummary(baseAmount, taxAmount, discountAmount, finalAmount);
    }

    @Override
    public double calculateTotal(double baseAmount, double taxRate) {
        return calculateTotalWithTax(baseAmount, taxRate);
    }

    @Override
    public String toString() {
        return "Bill{" +
                "appointmentId='" + appointmentId + "', baseAmount=" + baseAmount +
                ", taxRate=" + taxRate + ", discountRate=" + discountRate +
                ", summary=" + summary +
                "}";
    }
}
