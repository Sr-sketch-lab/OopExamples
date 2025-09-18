package com.codegnan.OopExamples;
class Student{
	String name;
	int[] marks;
	public void setDetails(String n,int[] m) {
		name=n;
		marks=m;
	}
	int calculateTotal() {
		int total=0;
		for(int marks : marks) {
			total+=marks;
		}
		return total;
	}
	double calculateAverage() {
		int total=calculateTotal();
		return(double)total/marks.length;
	}
	void displayDetails() {
		int total=calculateTotal();
		double average=calculateAverage();
		
		System.out.println("Student Name: " +name);
		System.out.println("Total Marks:"+total);
		System.out.println("Average Marks:"+average);
	}
}
public class StudentMarks {

	public static void main(String[] args) {
		Student s1=new Student();
		String studentName="Sruthika";
		int[] studentMarks= {80,75,85,83,95};
		s1.setDetails(studentName, studentMarks);
		s1.displayDetails();
		
	}

}
