package com.java.basics.exception;

public class UserDefinedAgeCheck {
	
	public void checkEligibility(int age) {
        if (age >= 18) {
            System.out.println("Eligible to vote ");
        } else {
            
            throw new AgeNotEligibleException("Age is below 18, not eligible to vote ");
        }
    }
}
	


