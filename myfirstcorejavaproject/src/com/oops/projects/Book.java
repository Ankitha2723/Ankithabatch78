package com.oops.projects;

public class Book {
	private int bookId;
	private String bookName;
	private String author;
	private double price;
	private int year;
	public void displayBook() {
		System.out.println("Book [bookId=" + bookId + ", bookName=" + bookName + ", author=" + author + ", price="
				+ price + ", year=" + year + "]");
	}

	public Book(int bookId, String bookName, String author, double price, int year) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.price = price;
		this.year = year;
	}

	public Book() {

	}
	public void setbookId(int bookId) {
		this.bookId=bookId;
	}
	public int getbookId() {
		return bookId;
	}
	public void setbookName(String bookName ) {
		this.bookName=bookName;
	}
	public String getbookName() {
		return bookName;
	}
	public void setauthor(String author ) {
		this.author=author;
	}
	public String getauthor() {
		return author;
	}
	public void setprice(double price) {
		this.price=price;
	}
	public double getprice() {
		return price;
	}
	public void setyear(int year) {
		this.year=year;
	}
	public int getyear() {
		return year;
	}


}
