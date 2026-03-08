package day2;

import java.util.HashMap;
import java.util.Map;

public class DataType {

	public static void main(String[] args) {
		//Data type represents type of data
		//1) Primitive data type
        //2) Non- primitive data type/Collections/

 /*  1) Primitive data types
i) byte,short, int,long.- non decimal number.
ii) float,double - decimal numbers.
iii) char- Single Char.
iV) boolean - true/false.*/
 
	// 	2- Non primitive data types/Collections.
		/*
		 * String
		 * ArrayaList
		 * HashMap
		 * */
		byte b = 120;
		int a[] = new int [100];
		a[0]=101;
		a[1]=102;
		a[4]=104;
		String s ="Vamshi";
		String u="Vamshi";
		String t = new String("Vamshi");
		
		//System.out.println(s==u);
		System.out.println(s.equals(t));
//		int x =7;
//		System.out.println(++x +","+--x+","+ x++ +","+ x);
	    Map<Character, String> mymap = new HashMap<Character, String>();
	    mymap.put('C', "Carrot");
	    mymap.put('c', "Chapathi'");
	    System.out.println(mymap);
	    double db = 12.55;
	    float fl=487.502f;
	    char ch ='G';//Valid
	  String ch1 = "ABC";//Valid
	  boolean bl=false; // Default value is true;
	  System.out.println(!!bl);
	}

}
