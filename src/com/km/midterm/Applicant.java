package com.km.midterm;

public abstract class Applicant {

	protected final String firstName;
	protected final String lastName;
	protected final int siNumber;

	public Applicant(String firstName, String lastName, int siNumber) {

		this.firstName = firstName;
		this.lastName = lastName;
		if (firstName == null || lastName == null) {// validation for null(empty) inputs for firstName/LastName/

		}
		if (siNumber <= 0) { // validation to ensure siNumber is a proper + int value
			throw new IllegalArgumentException("invalid social insurance number");
		}
		this.siNumber = siNumber;

	}

	public abstract double Earnings(); // abstract method to get the earnings amount

}
