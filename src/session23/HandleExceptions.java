package session23;

import java.util.Scanner;

public class HandleExceptions {
	
	public static void main(String[] args) {
		
		System.out.println("Program started...");
		Scanner sc = new Scanner(System.in);
		
		//Example 1
		System.out.println("Enter your number");
		 int num=sc.nextInt();
		 
		 
		 try {
		 
		 System.out.println(100/num);
		 }
		 
		 catch(ArithmeticException e) {
			 
			 System.out.println("Invalid Input");
		 }
		 
		 
		 
		 System.out.println("Program completed ....");
	}

}
