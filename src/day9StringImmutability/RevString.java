package day9StringImmutability;

import java.util.Scanner;

public class RevString {

	public static void main(String[] args) {
		
	   Scanner sc = new Scanner(System.in);
	   String rev="";
	   System.out.println("Enter any String");
	   String input=sc.nextLine();
//	   for(int i=input.length()-1;i>=0;i--) {
//		  rev+= input.charAt(i);
//	   }
//	   System.out.println("Rever of input is :"+rev);
	   char ch[]=input.toCharArray();
	   for (int i=ch.length-1;i>=0;i--) {
		   rev=rev+ch[i];
	   }System.out.println(rev);
	   
	  sc.close();
	   
	}
}
