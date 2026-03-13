package day7ArryaSearch;

public class StudentMain {

	public static void main(String[] args) {
		// Declares an array of student
					Student[] arr;
					
					//Allocating memory for 5 Student of type Studentd
					arr= new Student[5];
					
					//initializing the elements of the array;
					arr[0]= new Student(1, "Aman");
					arr[1]= new Student(2, "Vamshi");
					arr[2]= new Student(3, "rahul");
					arr[3]= new Student(4, "Ram");
					arr[4]= new Student(5, "Lakshman");
					
					// Retrieve the Student data
					
					for(int i=0; i<arr.length;i++) {
						System.out.println( "Element at " +i+ " - "+ arr[i].roll_no +" and "+arr[i].name);
					}
				}

	}


