package com.codegnan.javaapp16022026.program;

import java.io.Console;

public class MainProgram4 {
	public static void main(String[] args) {
		Console console = System.console();

		System.out.print("Enter Email ID: ");
		String inputEmailId = console.readLine();
		System.out.print("Enter Password: ");
		char[] inputPassword = console.readPassword();
		String password = new String(inputPassword);
		
		System.out.println();
			
		System.out.println("Your Email ID: " + inputEmailId);
		System.out.println("Your Password: " + password);
	}
}

