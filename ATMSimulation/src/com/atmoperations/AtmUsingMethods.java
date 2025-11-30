package com.atmoperations;

import java.util.Scanner;

public class AtmUsingMethods {
	static Scanner sc = new Scanner(System.in);
	static int pin = 123;
	static double balance = 1000;
	
	
	public static boolean verifyPin() {
		System.out.println("Enter your ATM Pin: ");
		int enteredPin = sc.nextInt();
		return enteredPin == pin;
		
	}
	public static void showMenu() {
		System.out.println("*** Welcome to ATM ***");
		System.out.println("Enter 1 : Check Balance");
		System.out.println("Enter 2 : Deposite Amount");
		System.out.println("Enter 3 : Withdraw Amount");
		System.out.println("Enter 4: Exit");
		System.out.println("Enter Your Choice: ");
	}
	public static void checkBal() {
		System.out.println("Current Balance: "+balance +" rs");
		
		
	}
	public static void depositeAmount() {
		System.out.println("Enter Amount to deposite : ");
		double depositeAmount = sc.nextDouble();
		if(depositeAmount> 0) {
			balance += depositeAmount;
			System.out.println(depositeAmount+" rs deposited successfully");
		}else {
			System.out.println("Invalid amount");
		}
		
	}
	public static void withdrawAmount() {
		System.out.println("Enter amount to withdraw: ");
		double withdrwaAmount = sc.nextDouble();
		if(withdrwaAmount > 0 && withdrwaAmount <= balance) {
			balance -= withdrwaAmount;
			System.out.println(withdrwaAmount + " rs withdrawen Successfully");
		}else {
			System.out.println("Insufficient Bank Balance");
		}	
	}
	
	public static void main(String[] args) {
		if(!verifyPin()) {
			System.out.println("Incorrect Pin, Access Denied");
			return;
		}
		int choice;
		do {
			showMenu();
			choice = sc.nextInt();
			
			switch(choice) {
			case 1: checkBal();
			break;
			case 2: depositeAmount();
			break;
			case 3: withdrawAmount();
			break;
			case 4: System.out.println("Thank You for using ATM");
			break;
			default: System.out.println("Invalid choice");
			}
		}while(choice != 4);
		
	}

}
