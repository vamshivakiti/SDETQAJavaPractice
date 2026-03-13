package day14Inheritence;
class a{
	int a =100;
	void display() {
		System.out.println(a);
	}
	
	
}
class b extends a{
	
	int b;
	void show() {
		System.out.println(b);
	}
}
class c extends b{
	int c;
	void print() {
		System.out.println(c);
	}
}
public class InheritenceDemo {

	public static void main(String[] args) {
		b b1 = new b();
		System.out.println(b1.a);
		System.out.println(b1.b);
		b1.display();
		b1.show();
	
		c objc = new c();
		objc.c=100;
		objc.b=202;
		objc.show();
	}
		
	}

