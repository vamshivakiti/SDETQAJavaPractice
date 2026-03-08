package day4ConditionalStatements;

import java.util.Scanner;

public class IfelsenestedLoop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a value");
		int a=sc.nextInt();
		System.out.println("Please enter b value");
		int b=sc.nextInt();
		System.out.println("Please enter c value");
		int c=sc.nextInt();
		//int a=10,b=50,c=30;
		if(a>b && a>c) {
			System.out.println("Largest is;"+a);
		}
		else if(b>a && b>c) {
			System.out.println("Largesr is :"+b);
		}
		else  {
			System.out.println("Largest is:"+c);
		}
	}

}
