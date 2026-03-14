package day16AbstractandInterface;
/*
 * An interface is a blue print of class
 * Interface class declared with keyword Interface
 * Interface contains(by default) only final and static variable
 * Interface contains abstract methods/ from Java 8 contains default and static
 * all methods in are by default public 
 * An interface extends another interface
 * But a class Implements Interface
 * class extends class
 * interface extends interface
 * But... class implements Interface
 * We can create an object to interface
 * */
 interface InterfaceDemo {
 
	int x=100; // By default final and static
	int y =200;
	 
	void m();
	 static  void m1() {
		System.out.println("ststic m2 method");
	}
	
	 default void  m2() {
		System.out.println("dfault m2 param");
	}
	 void m3();//abstract method
	 	 
}


 