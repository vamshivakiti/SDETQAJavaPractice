package day15MethodOverriding;

class Parent{
	String house(){
		return "singleStore";
	}
}

class Child extends Parent{
	String house(){
		return "Duplex";
	}
}
class GrandChild extends Child{
	String house(){
		return "Ammuka Dend**";
	}
}

public class OverrrideDemo2 {

	public static void main(String[] args) {
		GrandChild gc = new GrandChild();
		System.out.println(gc.house());
       Child ch = new Child();
       System.out.println(ch.house());
	}

}
