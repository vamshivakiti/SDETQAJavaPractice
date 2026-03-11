package day7ArryaSearch;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SortingArray {

	public static void main(String[] args) {
	int arr[]= {88,23,1,34,1,7,99,44,63,3,2};
	//System.out.println(Arrays.toString(arr));
	Arrays.sort(arr);
	System.out.println(Arrays.toString(arr));
	for(int i =0; i<=arr.length-1;i++) {
		System.out.print(arr[i]+",");
	}

	}

}
