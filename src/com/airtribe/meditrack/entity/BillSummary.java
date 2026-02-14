package com.airtribe.meditrack.entity;

public final class BillSummary {
    private final double baseAmount;
    private final double taxAmount;
    private final double discountAmount;
    private final double finalAmount;

    public BillSummary(double baseAmount, double taxAmount, double discountAmount, double finalAmount) {
        this.baseAmount = baseAmount;
        this.taxAmount = taxAmount;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
    }


    public double getBaseAmount() {
        return baseAmount;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    @Override
    public String toString() {
        return "BillSummary{" +
                "baseAmount=" + baseAmount +
                ", taxAmount=" + taxAmount +
                ", discountAmount=" + discountAmount +
                ", finalAmount=" + finalAmount +
                "}";
    }
}

