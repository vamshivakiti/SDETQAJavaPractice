package day9StringImmutability;

public class StringComparisson {

	public static void main(String[] args) {
		// Case 1:
		String s = "Vamshi";
		String s1="Vamshi";
		System.out.println(s==s1);//true
		System.out.println(s.equals(s1));///true
		
		
         String s2 = new String("Welcome");
         String s3 = new String("Welcome");
         
         System.out.println(s2==s3);//false
         System.out.println(s2.equals(s3));//true
         
         String a1 = "Welcome";
         String a2 = new String("Welcome");
         System.out.println(a1==a2);// false
         String a3=a2;
        		 System.out.println(a2==a3);//true
        		 
        		 System.out.println(a1==a3);//false
         
         

	}

}
