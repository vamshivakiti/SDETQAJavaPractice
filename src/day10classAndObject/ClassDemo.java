package day10classAndObject;

public class ClassDemo {
	
	int Stu_rollNum;
	String Stu_Name;
	String Class;
	
	 ClassDemo(int Stu_rollnum , String stu_Name , String Class) {
		Stu_rollNum=Stu_rollnum;
		Stu_Name=stu_Name;
		this.Class=Class;
	}
	
	public void printDetails() {
		// TODO Auto-generated method stub
		System.out.println(Stu_rollNum +","+Stu_Name+","+Class);	}

}
