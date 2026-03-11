package day3Operators;

import java.util.Scanner;

public class Operatorsdemo {

	public static void main(String[] args) {
		// Logical Operator && , ||,!.
		int a1 =10;
		int a2=20;
		boolean x = true;
		boolean y = false;
		System.out.println(x && y);//false
		
		boolean a = true;
		boolean b = true;
		System.out.println(!a && !b );
        System.out.println(a1<a2);
        //ternary operators
      //  int j =(100<200)? 100:200;
       // System.out.println(j);
        Scanner sc= new Scanner(System.in);
        System.out.println("Please enter the person age");
        int age =sc.nextInt();
        if(age<=100) {
        if(age>=0) {
        String confirmations=(age>=18) ? "elegeble to drink" : "Not-elegeble";
        System.out.println(confirmations);}
	}else {
		System.out.println("Enter the age reality number ");
		}
	}

}
