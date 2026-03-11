package day7ArryaSearch;

import java.util.Arrays;
import java.util.Iterator;

public class SortingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s[]= {"Vamshi", "Sangetha", "Sreehitha", "Dhanu"};
		Arrays.toString(s);
		System.out.println("Before Sort"+ Arrays.toString(s));
		Arrays.sort(s);
		System.out.println("After Sort"+Arrays.toString(s));
		String input="Vamshi Krishna Vakiti";
		String rev="";
		for(int i =input.length()-1;i>=0;i--) {
			rev=rev+input.charAt(i);
		}
     System.out.println("After rev :"+rev);
	}

}
