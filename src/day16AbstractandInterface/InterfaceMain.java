package day16AbstractandInterface;

public class InterfaceMain implements InterfaceDemo {
	
		 
		    public  void m() {
		    	 System.out.println("This is m implemented");
		     }
			public void m3() {
				System.out.println("This is m3");
			}
			void m4() {
				System.out.println("This is m4 from class");
			}
	public static void main(String[] args) {
		InterfaceMain im = new InterfaceMain();
				//Scenario 1
				im.m();
				im.m2();
				InterfaceDemo.m1();
				im.m3();
				im.m4();
				System.out.println("-----------------------");
				// Scenario 2
				InterfaceDemo id = new InterfaceMain();
				id.m();
				id.m2();
				id.m3();
				InterfaceDemo.m1();
				
			}
		}	

