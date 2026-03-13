package day14Inheritence;

public class PassingParamstoMain {

	public static void main(String args[]) {
		System.out.println("this is main method");
      System.out.println(args.length);
       for (String a: args) {
    	   System.out.print(a);
       } 
	}

}
