package day18ExceptionHandling;

import java.util.Scanner;

public class ExceptionDemo {
/*
 * Types of exceptions
 * 1) Checked exceptions- checked by java compiler
 * 2) Unchecked exceptions - not identified by Java compiler
 * 
 * Unchecked Exceptions:*/
	public static void main(String[] args) {
		//Arthemetic exception
		System.out.println("Program start....");
		Scanner sc = new Scanner(System.in);
		int input=sc.nextInt();
		try{
		System.out.println(100/input);
		}catch(ArithmeticException e){
			System.out.println("Invalid input");
		}
		System.out.println("End of program");
	}
	
	
	
}
