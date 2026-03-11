package day6Arryas;

public class SingleArraydemo {

	public static void main(String[] args) {
		int arr[]= new int[10];
		arr[0]=100;
		arr[1]=101;
		arr[2]=102;
		arr[3]=103;
		arr[4]=104;
		System.out.println(arr[4]+" "+arr[9]);
		
		int []arr1= {100,200,300,400};
		System.out.println(arr[3]);
		for(int i=0;i<arr1.length;i++) {
			System.out.println(arr1[i]);
		}
		for(int x: arr1) {
			System.out.println(x);
		}

	}

}
