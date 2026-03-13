package day12Polymorphism;

public class ConstructorOverloading {
	
	ConstructorOverloading(){}
	ConstructorOverloading(int a , int b){
			System.out.println(a+b);
	}
	public static void main(String[] args) {
		ConstructorOverloading co = new ConstructorOverloading(14,15);
ConstructorOverloading.main1(args);
	}
	public static void main1(String[] args) {
		
		ConstructorOverloading co = new ConstructorOverloading(15,15);
		
	}

}
