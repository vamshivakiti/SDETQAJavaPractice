package day18ExceptionHandling;

import java.util.Scanner;

public class HnadleExceptions {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any input greater than 0");
		int intput=sc.nextInt();
		try {
			System.out.println(10/intput);
		}
		catch(ArithmeticException e) {
			System.out.println("Enter input greater than 0");
		}
			
	}
	

}
