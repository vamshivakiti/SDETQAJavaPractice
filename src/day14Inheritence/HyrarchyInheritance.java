package day14Inheritence;

class parent{
	void display(int a) {
		System.out.println(a);
	}
}

class child extends parent{
	void show(int b) {
		System.out.println(b);
	}
	
}

class child2 extends parent{
	
	void print(int c) {
		System.out.println(c);
	}
}

public class HyrarchyInheritance {

	public static void main(String[] args) {
		child2 c2 = new child2();
		c2.print(200);
		c2.display(101);
	}

}
