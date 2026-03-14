  package day15MethodOverriding;
 //Final keyword can be added to Variables, Methods and Class.
  // an final variable , Method or class cannot be modified in child classes.
  
class Test{
	final int a =10;
	 void m1(int a, int b) {
		 System.out.println(a+b);
	 }
}
  class Test1{
	  final void m() {
		  System.out.println("This is method from Test1");
	  }
  }
  class Test2 extends Test1{
	  void m(int a) {//Overloading is fine with final method
		  System.out.println(a*a);
	  }
  }
public class FinalKeyDemo {

	public static void main(String[] args) {
		Test t = new Test();
		System.out.println(t.a);
//		t.a=200;
//		System.out.println(t.a);

	}

}
