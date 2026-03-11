package day6Arryas;

public class DoubleArray {

	public static void main(String[] args) {
	int arr[][] = new int[3][2];
	arr[0][0]= 100;
	arr[0][1]=200;
	
	arr[1][0]=300;
	arr[1][1]=400;
	
	arr[2][0]=500;
	arr[2][1]=600;
	
	//System.out.println(arr[2][1]);
	
	int arr1[][]= {{100,200},
			       {300,400},
			       {500,600}};
	
for(int r=0;r<arr.length;r++) {
	
	for(int c=0;c<=arr[r].length-1;c++) {
		System.out.print(arr[r][c]+" ");
	}
	System.out.println();
}

	}

}
