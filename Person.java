package com.codegnan.OopExamples;

public class Person {
	String name;
	int age;
	//constructor
	public Person(String name,int age) {
		System.out.println("constructor");
		this.name=name;
		this.age=age;
	}
	public static void main(String[] args) {
		Person p1=new Person("sruthika",21);
		System.out.println(p1.name+"-----"+p1.age);
		Person p2=new Person("kavya",22);
		System.out.println(p2.name+"-----"+p2.age);
	}
}
