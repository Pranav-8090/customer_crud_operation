package com.Tka.may6;

import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		CustomerController c = new CustomerController(); 
		
		while(true) {
			System.out.println("**************************************************"
					+ "\n1.Add \n2.deposit \n3.withdraw \n4.Display \n5.Delete  \n6.Exit"
					+ "\n**************************************************");
			int ch = sc.nextInt();
			
			switch(ch) {
			
			case 1:
				 System.out.println("Enter cid, name, age, email, balance:");
				 c.add(sc.nextInt(), sc.next(), sc.nextInt(), sc.next(), sc.nextDouble());
				break;
				
			case 2: 
				System.out.println("Enter cid & amount");
				c.deposit(sc.nextInt(), sc.nextDouble());
				break;
				
			case 3:
				System.out.println("Enter cid & amount");
				c.withdraw(sc.nextInt(), sc.nextDouble());
				break;
				
			case 4:
				c.display();
				break;
				
			case 5:
				System.out.println("Enter Cid");
				c.delete(sc.nextInt());
				break;
			
			case 6:
				
				System.exit(0);
			}
		}
	}
}
