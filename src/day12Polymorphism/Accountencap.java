package day12Polymorphism;

public class Accountencap {
  private int accNo;
  private String name;
  private double balance;
  
  void setAccNum(int accNo) {
	  this.accNo=accNo;
  }
  int getAccNo() {
	  return (accNo);
  }
  void setaccName(String name) {
	  this.name=name;
  }
  String getName() {
	  return name;
  }
  public double getBalance() {
	return balance;
  }
  public void setBalance(double balance) {
	this.balance = balance;
  }
	
}
