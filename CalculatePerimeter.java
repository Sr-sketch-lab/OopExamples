package com.codegnan.OopExamples;

public class CalculatePerimeter {
	public static double rectangleperimeter(double length,double width) {
		return 2*(length+width);
	}
	public static double squareperimeter(double side) {
		return 4*side;
	}
	public static double circleperimeter(double radius) {
		return 2*3.14*radius;
	}
	public static double triangleperimeter(double a,double b,double c) {
		return a+b+c;
	}
	public static double parallelogramperimeter(double base,double side) {
		return 2*(base+side);
	}

	public static void main(String[] args) {
		System.out.println("Rectangle Perimeter: "+rectangleperimeter(10,5));
		System.out.println("Square Perimeter: "+squareperimeter(6));
		System.out.println("Circle Perimeter: "+circleperimeter(7));
		System.out.println("Triangle Perimeter: "+triangleperimeter(3,4,5));
		System.out.println("Parallelogram Perimeter: "+parallelogramperimeter(8,5));
	}

}
