package day14Inheritence;

public class B extends A{
    void carLoan(){
    	System.out.println("Car loan");
    }
   // void personalLoan() {System.out.println("B class personl loan");}
	public static void main(String[] args) {
		B b1 = new B();
		b1.personalLoan();
		b1.personalLoan();
	
	}
}
