package com.km.midterm;

public class CommissionApplicant extends Applicant {

	double grossSales;
	double commissionRate;

	public CommissionApplicant(String firstName, String lastName, int siNumber, double grossSales,
			double commissionRate) {
		super(firstName, lastName, siNumber);// calls superclass constructor

		if (grossSales <= 0 || commissionRate <= 0) { // ensures an exception is thrown if an invalid grossSales or
														// commissionRate is submitted
			throw new IllegalArgumentException("balance cannot be less than 0");
		}

		this.grossSales = grossSales;
		this.commissionRate = commissionRate;

	}

	@Override // overrides abstract method Earnings(double)
	public double Earnings() {
		// double earnings = (grossSales*commissionRate)+grossSales;

		return ((grossSales * commissionRate) + grossSales); // calculates total earnings and returns the value

	}

	@Override // overrides the toString method to display application defined string
	public String toString() {

		return firstName + " " + lastName + "has earned: $" + Earnings() + " on $" + grossSales + " sales and a "
				+ commissionRate + " commission rate.";
	}
}
