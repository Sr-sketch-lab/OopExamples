package com.codegnan.OopExamples;

public class Book {
	String title;
	String author;
	boolean isAvailable;
	
	public Book(String title, String author) {
		super();
		this.title = title;
		this.author = author;
		this.isAvailable = true;
	}
	public void borrowBook() {
		if(isAvailable){
		isAvailable=false;
		System.out.println(title+" has been Borrowed");
		}else {
			System.out.println(title+"is already borrowed. Not available");
		}
	}
	public void returnBook() {
		if(!isAvailable) {
		isAvailable=true;
		System.out.println(title+" has been returrned");
		}else {
			System.out.println(title+"was not borrowed.cannot return");
		}
	}
	public void displayInfo() {
		System.out.println("Title: "+title);
		System.out.println("Author: "+author);
		System.out.println("Available:"+(isAvailable? "Yes":"No"));
		
	}

}

