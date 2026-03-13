package day15MethodOverriding;
 
class Bank{
	double roi(){
		return 0;
	}
}

class ICICI extends Bank{
	 double roi(){
		return 10.0;
	}
}
 class SBI extends Bank{
	double roi(){
		 return 7.5;
	 }
 }

public class OverrideDemo {

	public static void main(String[] args) {
	  ICICI ic = new ICICI();
	  double ROi=ic.roi();
	  System.out.println("ICICI ROI :"+ROi+"%");
	  SBI sbi = new SBI();
	 System.out.println( "SBI ROI :"+sbi.roi()+"%");

	}

}
