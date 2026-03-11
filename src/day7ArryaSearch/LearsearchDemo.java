package day7ArryaSearch;

public class LearsearchDemo {

	public static void main(String[] args) {
		int arr[]= {777,303,55,888,983,10,10,000,111};
		int count=0;
		int matchvalue=55;
		boolean status = false;
		for(int x :arr) {
			if (x== matchvalue ) {
				//System.out.println("Found"+x);
				status=true;
				count++;
			}		
		}if(status==false) {
		System.out.println("Not found");
	}
		System.out.println(count);
		}

}
