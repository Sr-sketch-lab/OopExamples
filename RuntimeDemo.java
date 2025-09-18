package com.codegnan.OopExamples;
import java.util.Date;

public class RuntimeDemo {

	public static void main(String[] args) {
		Runtime r= Runtime.getRuntime();
		System.out.println("Total memory of the Heap : "+r.totalMemory());
		System.out.println("Free memory of the Heap : "+r.freeMemory());
		for(int i=0;i<10000;i++) {
			Date d=new Date();
			d=null;
		}
		System.out.println("Free memory of the Heap : "+r.freeMemory());
		r.gc();
		System.out.println("Free memory of the Heap : "+r.freeMemory());

	}

}
