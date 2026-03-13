package day12Polymorphism;

public class MethodOverloading {
// To acheive the MO name of the method should be same, signature should be different
	// number of parameters should be diff, order of parameters should be diffe.
	int a=10, b=30 ;
	void sum(int a , int b) {
		System.out.println(a+b);
	}
	void sum(int a, int b , int c) {
		System.out.println(a+b+c);
	}
	void sum(double a,double b ) {
		System.out.println(a+b);
	}
	void sum(double x, int y) {
		System.out.println(x+y);
	}
	void sum(int x, double y) {
		System.out.println(x+y);
	}
	void sum() {
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		MethodOverloading mo = new MethodOverloading();
		mo.sum(10, 20, 30);
		mo.sum(20, 30);
		mo.sum(20.00, 44.44);
		mo.sum(33.33, 30);
		mo.sum(22, 67.99);
		mo.sum();

	}

}
