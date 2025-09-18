package com.codegnan.OopExamples;

public class BoxDemo {
	double height;
	double width;
	double depth;
	
	
	public BoxDemo(double height, double width, double depth) {
		super();
		this.height = height;
		this.width = width;
		this.depth = depth;
	}
	
	//without return without para
	public void volume() {
		System.out.println("Box Volume is: ");
		System.out.println(height*depth*width);
	}
	//without return with para
	public void setDim(double h,double w,double d) {
		double volume=h*w*d;
		System.out.println("Volume is: "+volume);
	}
	//with return without para
	public double vol() {
		return height*width*depth;
	}
	//with return with para
	public double calculateVolume(double h1,double w1, double d1) {
		return h1*w1*d1;
	}
	public static void main(String[] args) {
		BoxDemo b1=new BoxDemo(3.0,2.0,3.0);
		b1.volume();
		b1.setDim(10.0, 20.0, 3.0);
		BoxDemo b2=new BoxDemo(4.0,2.0,5.0);
		System.out.println("Box 2 volume is: "+b2.vol());
		System.out.println("Box Calculator volume is: "+b2.calculateVolume(4.0,2.0,5.0));

	}

}
