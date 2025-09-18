package com.codegnan.OopExamples;

public class Car {
	String brand;
	String model;
	int year;
	
	public Car(String brand,String model,int year) {
		this.brand=brand;
		this.model=model;
		this.year=year;
	}
	public Car(Car anotherCar) {
		this.brand=anotherCar.brand;
		this.model=anotherCar.model;
		this.year=anotherCar.year;
	}
	public Car() {
		
	}
	//non static method
	public void displayCarDetails() {
		System.out.println("Car Brand: "+brand);
		System.out.println("Car Model: "+model);
		System.out.println("Car Year: "+year);
	}

	public static void main(String[] args) {
	
		Car defaultCar=new Car();
		defaultCar.displayCarDetails();
		Car parameterConstructor=new Car("Honda","Carmy",2020);
		parameterConstructor.displayCarDetails();
		
		System.out.println("Copy Constructor");
		Car copyCar=new Car(parameterConstructor);
		copyCar.displayCarDetails();

	}

}
