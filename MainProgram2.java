package com.codegnan.javaapp16022026.program;

import java.util.ArrayList;
import java.util.Scanner;

public class MainProgram2 {
	public static void main(String[] args) {
		ArrayList employeedata = new ArrayList();
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter EmployeeId: ");
		int inputEmployeeId = scanner.nextInt();
		System.out.print("Enter First Name: ");
		String inputFirstName = scanner.next();
		System.out.print("Enter Last Name: ");
		String inputLastName = scanner.next();
		System.out.print("Enter Gender: ");
		String inputGender = scanner.next();
		System.out.print("Enter Weight: ");
		double inputweight = scanner.nextDouble();
		System.out.print("Is Married? (type true or false):");
		boolean inputMaritalStatus = scanner.nextBoolean();
		
		employeedata.add(inputEmployeeId);
		employeedata.add(inputFirstName);
		employeedata.add(inputLastName);
		employeedata.add(inputGender);
		employeedata.add(inputweight);
		employeedata.add(inputMaritalStatus);
		
		System.out.println(employeedata);
		
		System.out.print("Enter Email Address: ");
		String inputEmailAddress = scanner.next();
		System.out.print("Enter Mobile Number: ");
		String inputMobileNumber = scanner.next();
		
		employeedata.add(inputEmailAddress);
		employeedata.add(inputMobileNumber);
		
		System.out.println(employeedata);
		
	}

}
