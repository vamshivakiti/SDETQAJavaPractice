package day15MethodOverriding;
// Overriding Vs Overloading
/*
 * 1)Overriding possible only in multiple classes, Overloading possible
 * in Single and multiple classes
 * 2)Signature should not change for overriding, Signature should change for overloading
 * 3)Method name should be same for both Overriding and overloading
 * 4) Overriding - Inheritance, Overloading- Polymorphism.
 * */

class xyz{
	void m1(int a){
		System.out.println(a);
	}
	void m2(int b) {
		System.out.println(b);
	}
}
class ABC extends xyz{
	void m1(int a) {
		System.out.println(a+a);
	}
	void m2(int a, int b) {
		System.out.println(a+b);
	}
}


public class OverrridingVSOverloading {
public static void main(String[] args) {
	ABC abc = new ABC();
	abc.m1(10);//Overriding
	abc.m2(30, 40);// Overloading
}
}
