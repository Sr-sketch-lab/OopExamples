package com.codegnan.OopExamples;

public class EmployeeTest {

	public static void main(String[] args) {
		Employee emp= new Employee();
		emp.setDetails("sruthika",30000);
		double grossSalary=emp.grossSalary();
		
		System.out.println("Employee Name: "+emp.name);
		System.out.println("Employee Basic Salary: "+emp.basicSalary);
		System.out.println("HRA allowance is :"+emp.calculateHRA());
		System.out.println("DA allowance is :"+emp.calculateDA());
		System.out.println("Gross Salary: "+grossSalary);

	}

}
