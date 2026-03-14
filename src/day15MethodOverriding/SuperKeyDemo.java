package day15MethodOverriding;

//Super keyword is used to invoke immediate parent class variables, methods

class a{
	int x=100;
	void m1() {
		System.out.println("A class method");
	}
	void eat() {
		System.out.println("eating rice");
	}
}
class ba extends a
{
	int x=200;
	void m1() {
		System.out.println(super.x);
	}
	void eat() {
		System.out.println("eating Chepathi");
		super.eat();
	}
}
public class SuperKeyDemo {
	
	public static void main(String[] args) {
		ba BA = new ba();
		
     BA.m1();
     BA.eat();
	
		

	}

}
