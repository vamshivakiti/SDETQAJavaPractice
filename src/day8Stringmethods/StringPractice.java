package day8Stringmethods;

public class StringPractice {

	public static void main(String[] args) {
		String s = "Vamshi";
		String s1="Krishna";
		s.concat("Krishna");

		System.out.println(s);
		String s3=s.concat(" "+s1);
		System.out.println(s3);
		String ja = "Java test   ";
		System.out.println(ja.trim());
		StringBuilder str = new  StringBuilder("Vamshi");
		System.out.println(str.reverse());
		System.out.println( str.append(99.00f));
		System.out.println(ja.charAt(3));
        
		String UC= "AUTOMATION TESTING";
		System.out.println(UC.toLowerCase());
		String k1="";
		System.out.println("hi this is vamshi"+ja);
		for(int k= UC.length()-1; k>=0;k--) {
			k1+=UC.charAt(k);
		}
        System.out.println(k1);
        
        
	}

}
