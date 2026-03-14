package day18ExceptionHandling;

import java.util.Scanner;

public class InderOutOfBond {

	public static void main(String[] args) {
		int a[]= new int[6];
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any position from 0-5");
		int pos=sc.nextInt();
		System.out.println("Enter any value");
		int value=sc.nextInt();
		try {
		a[pos]=value;
	}catch (ArrayIndexOutOfBoundsException e) {
		System.out.println("Enter only position between 0-5");
	}
		finally {
			sc.close();
		}
		System.out.println("Enter value is "+a[pos]);
	}
	
	}
