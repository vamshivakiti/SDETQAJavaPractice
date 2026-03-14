package day15MethodOverriding;


class A{
	static void m(int a) {
		System.out.println(a);
	}
}

class b extends A{
	static void m(int a, int b) {
		System.out.println(a*b);
	}
}
public class StaticDemo {
	
	

	public static void main(String[] args) {
	b bobj = new b();
	bobj.m(10, 11);

	}

}
