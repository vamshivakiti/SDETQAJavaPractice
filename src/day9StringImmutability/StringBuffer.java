package day9StringImmutability;

public class StringBuffer {

	public static void main(String[] args) {
		StringBuffer sbuffer= new StringBuffer();
		StringBuilder sbuilder = new StringBuilder("Vamshi Krishna");
		System.out.println(sbuilder.reverse());
		String s = "Sangeetha";
		String s1=sbuffer.toString();
		System.out.println(s1);

	}

}
