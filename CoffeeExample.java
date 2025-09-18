package com.codegnan.OopExamples;

public class CoffeeExample {

	public static void main(String[] args) {
		Coffee firstorder=new Coffee("Latte","Large","Yes");
		Coffee secondorder=new Coffee("Espresso","Medium","No");
		Coffee thirdorder=new Coffee("Cappuccino","Small","No");
		
		System.out.println("Customer Coffee Orders:");
		firstorder.displayOrder();
		secondorder.displayOrder();
		thirdorder.displayOrder();
	}
}
