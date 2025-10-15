package com.km.midterm;

public class HourlyApplicant extends Applicant {

	double wage;
	double hours;

	public HourlyApplicant(String firstName, String lastName, int siNumber, double wage, double hours) {
		super(firstName, lastName, siNumber);// calls superclass constructor

		if (wage <= 0 || hours <= 0) { // ensures an exception is thrown if an invalid wage or hours is submitted
			throw new IllegalArgumentException("balance cannot be less than 0");
		}

		this.wage = wage;
		this.hours = hours;

	}

	@Override // overrides abstract method Earnings(double)
	public double Earnings() {

		return (wage * hours); // calculates total earnings and returns the value
	}

	@Override//overrides the toString method to display application defined string
	public String toString() {

		return firstName + " " + lastName
				+ "has earned: $" + Earnings() + " on $" + wage + " hourly wage working " + hours + " hours";
	}

}
