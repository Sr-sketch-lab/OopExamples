package com.codegnan.OopExamples;

public class Main {

	public static void main(String[] args) {
		//object creation
		Box mybox1=new Box(2.0,1.0,3.0);
		/*mybox1.height=1.0;
		mybox1.depth=2.0;
		mybox1.width=3.0;*/
		double vol;
		vol=mybox1.height*mybox1.width*mybox1.depth;
		System.out.println("Volume of Box1 is: "+vol);
		
		Box mybox2=new Box(2.0,4.0,1.0);
		/*mybox2.height=2.0;
		mybox2.depth=4.0;
		mybox2.width=5.0;*/
		vol=mybox2.height*mybox2.width*mybox2.depth;
		System.out.println("Volume of Box2 is: "+vol);
	}

}
