package day18ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckedExceptions {
	void m2() {}
	public static void main(String[] args) throws InterruptedException {
		CheckedExceptions ce = new CheckedExceptions();
		System.out.println("Progra started");
		System.out.println("Program in progress");
		 try {
		Thread.sleep(5000);
		 }
		 catch(InterruptedException ee){
			 
		 }
	
		
		try {
			FileInputStream fil = new FileInputStream("c://Test.txt");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			System.out.println("Program finished");
			System.out.println("Program exited");
		}
       
	}

}
