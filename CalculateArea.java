package com.codegnan.OopExamples;

public class CalculateArea {
	public double rectangleArea(double length,double width) {
		return length*width;
}
	public double circleArea(double radius) {
		return 3.14*radius*radius;
	}
	public double squareArea(double side) {
		return side*side;
	}
	public static double triangleArea(double base,double height) {
		return 0.5*base*height;
	}
	public static double trapezoidArea(double base1, double base2,double height) {
		return 0.5*(base1+base2)*height;
	}
	public static double parallelogramArea(double base, double height) {
		return base*height;
	}
	
	public static void main(String[] args) {
		CalculateArea area=new CalculateArea();
		System.out.println("Rectangle Area= "+area.rectangleArea(10,5));
		System.out.println("Circle Area="+area.circleArea(7));
		System.out.println("Square Area="+area.squareArea(5));
		System.out.println("Triangle Area="+CalculateArea.triangleArea(6, 8));
		System.out.println("Trapezoid Area="+trapezoidArea(5,7,4));
		System.out.println("Parallelogram Area="+parallelogramArea(8,5));
		
	}

}
