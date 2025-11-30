package com.atmoperations;

import java.util.Scanner;

public class Atm {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int pin=123;
		int balance= 1000;
		int enteredPin;
		
		System.out.println("Enter your ATM pin: ");
		enteredPin = sc.nextInt();
		
		if(enteredPin != pin) {
			System.out.println("Incorrect pin, Access denied");
			return;   //it is use because it will return and not showing mwnu
		} 
		
		int choice ;
		do {
			System.out.println("*** Welcome to ATM ***");
			System.out.println("Enter 1 for Check Balance");
			System.out.println("Enter 2 for Deposite Amount");
			System.out.println("Enter 3 for Withdraw Balance");
		    System.out.println("Enter 4 for Exit");
		    System.out.println("Enter Your choice : ");
		    choice = sc.nextInt();
		    
		    switch(choice) {
		    case 1: System.out.println("Current Balance: "+balance);
		    break;
		    case 2: System.out.println("Enter amount you want to deposite: ");
		            double deposite = sc.nextDouble();
		            if(deposite > 0) {
		            	balance += deposite;
		            	System.out.println(deposite +" rs "+"Amount deposited");
		            }else {
		            	System.out.println("Please enter valid amount");
		            }
		            break;
		    case 3 : System.out.println("Enter amount you want to withdraw: ");
		             double withdraw = sc.nextDouble();
		             if(withdraw <= balance && withdraw >0) {
		            	 balance -= withdraw;
		            	 System.out.println(withdraw+" rs "+"Amount Withdraw");
		             }else {
		            	 System.out.println("Insufficient balance");
		             }
		             break;
		    case 4: System.out.println("Thank You for using ATM");
		            break;
		    default:
		    	System.out.println("Invalid choice , Try Again");
		    }
		}while(choice != 4);
	}
	
	
}