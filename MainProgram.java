package com.codegnan.javaapp16022026.program;

import java.util.Scanner;

public class MainProgram {
	public static void main(String[] args) {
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
		
		System.out.println();
		
		
		String [] employeedata = {String.valueOf(inputEmployeeId),
				inputFirstName,
				inputLastName,
				inputGender,
				String.valueOf(inputweight),
				String.valueOf(inputMaritalStatus)
				};
		
		for(String object: employeedata) {
			System.out.println(object);
		}
		
//		System.out.println("Details Entered:");
//		System.out.println("Employee ID: " +inputEmployeeId);
//		System.out.println("First Name: "+ inputFirstName);
//		System.out.println("Last Name: "+ inputLastName);
//		System.out.println("Gender: "+ inputGender);
//		System.out.println("Weight: "+ inputweight);
//		System.out.println("Is Married? : "+ inputMaritalStatus);
	}

}
