package day18ExceptionHandling;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		System.out.println("Program started ......");
		int x=100;
		//String s = null;
	
		try {
		//System.out.println(s.length()); 
			System.out.println(	x/0);
		}
		catch (ArithmeticException e) {
			System.out.println("Arithmetic exception"+e.getMessage());
		}
		catch (NullPointerException e) {
			System.out.println("Nul pointer");
		}
		catch (NumberFormatException e) {
			System.out.println("Number format");
		}
		catch (Exception e) {
			System.out.println("Normal Exception");
		}
		finally {
			System.out.println("Program ends here");
		}
	}

}
