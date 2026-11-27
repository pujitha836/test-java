package com.oops;

public class puj {

	public static void main(String[] args) {
		book b1 = new book();
		b1.setBookId(-1);
		b1.setBookName("Java");
		b1.setBookAuthor("James");

		System.out.println(b1.getBookId());
		System.out.println(b1.getBookName());
		System.out.println(b1.getBookAuthor());
	}

}
