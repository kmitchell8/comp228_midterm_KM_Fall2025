package com.km.midterm;

import java.util.Scanner;

/* Kevon Mitchell
 * 301508202
 * Comp 229_midterm
 * October 15, 2025 
 */

public class ApplicantDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//double earnings;

		Scanner input = new Scanner(System.in);

		// Application input using override toString method
		
		HourlyApplicant hApplicant1 = new HourlyApplicant("Kev", "Mit", 1234567, 25.6, 10);
		System.out.println(hApplicant1);

		// user input for wage and hours
		System.out.println("please enter a your wage:");
		double wage = input.nextDouble();
		System.out.println("please enter hours worked:");
		double hour = input.nextDouble();
		HourlyApplicant hApplicant2 = new HourlyApplicant("Kev", "Mit", 1234567, wage, hour);		
		System.out.println(hApplicant2);

		// display total earnings by calling earnings method
		HourlyApplicant hApplicant3 = new HourlyApplicant("Kev", "Mit", 1234567, 25.6, 10);
		System.out.println("You have earned $" + hApplicant3.Earnings());
		
 
		
		
		// Application input using override toString method
		
		CommissionApplicant cApplicant1 = new CommissionApplicant("Kev", "Mit", 1234567, 250, 0.05);
		System.out.println(cApplicant1);

		// user input for grossSales and commission
		System.out.println("please enter a your gross sales amount:");
		double sAmount = input.nextDouble();
		System.out.println("please enter your commission rate:");
		double cRate = input.nextDouble();
		CommissionApplicant cApplicant2 = new CommissionApplicant("Kev", "Mit", 1234567, sAmount, cRate);		
		System.out.println(cApplicant2);

		// display earnings by calling earnings method
		CommissionApplicant cApplicant3 = new CommissionApplicant("Kev", "Mit", 1234567, 250, 0.05);
		System.out.println("You have earned $" + cApplicant3.Earnings());

		System.out.println();

		input.close();

	}

}
