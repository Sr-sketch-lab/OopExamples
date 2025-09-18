package com.codegnan.OopExamples;

public class LibrarySystem {

	public static void main(String[] args) {
		Book book1=new Book("Java Programming","James Gosling");
		Book book2=new Book("Python","Guido van rusian");
		System.out.println("Initial Book Information");
		book1.displayInfo();
		System.out.println("Borrowing Operations");
		book1.borrowBook();
		System.out.println("Return Operations");
		book1.returnBook();
		System.out.println("Updated information of the Book");
		book1.displayInfo();
		
		System.out.println("Initial Book Information");
		book2.displayInfo();
		System.out.println("Borrowing Operations");
		book2.borrowBook();
		System.out.println("Return Operations");
		book2.returnBook();
		System.out.println("Updated information of the Book");
		book2.displayInfo();
		

	}

}
