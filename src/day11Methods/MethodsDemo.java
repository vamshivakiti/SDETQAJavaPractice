package day11Methods;

public class MethodsDemo {
 //Method is group of statement which will perform tasks.
	//There are 4 types of methods are there.
	 /*
	  * a) Method with no params and return type
	  * b) method with no params with return type
	  * c) method takes params and no return type
	  * d) method takes params and have return type*/
	
	// No Parameters - No return type.
	
    void method1() {
		System.out.println("No params - No return");
	}
	
	 String method2() {
		return "No params with return type";
	}
	void method3(String message) {
		//message="This is no retyrn with params";
		System.out.println(message);
	}
	
	 String method4(String warning){
		 return warning;
		
	}
	
}
