package com.codegnan.OopExamples;

public class Coffee {
	String type;
	String size;
	String sugar;
	
	Coffee(String type,String size,String sugar){
		this.type=type;
		this.size=size;
		this.sugar=sugar;
	}
	
	void displayOrder() {
		System.out.println("Coffee Type:"+type);
		System.out.println("Coffee Size:"+size);
		System.out.println("Sugar:"+sugar);
	}

}
