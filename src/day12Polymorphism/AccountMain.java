package day12Polymorphism;

public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Accountencap ae = new Accountencap();
 //ae.accNo=1011;
 ae.setAccNum(101001408);
 System.out.println(ae.getAccNo());
 ae.setaccName("Ramulu");
 String n=ae.getName();
 System.out.println(n);
 ae.setBalance(22000.00);
 System.out.println(ae.getBalance());
	}

}
