package com.oops.projects;

public class LibraryserviceImp implements Libraryservice{
	


		Book[] books = new Book[2];
		int count = 0;
		
		// TODO Auto-generated method stub

	

	@Override
	public void createBook(Book book) {
		if(count<books.length) {
			books[count]=book;
			count++;
		
			
		}else {
			System.out.println("library is full!!!!!!!!");
			return;
		}
	
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateBook(int bookId, String bookName, String author, double price, int year) {
		System.out.println("trequest for updating book!!");
		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getbookId()) {
				Book book = books[i];
				book.setbookName(bookName);
				book.setauthor(author);
				book.setprice(price);
				book.setyear(year);
				System.out.println("book updated successully");
				return;
			}
		}

	}
		// TODO Auto-generated method stub
		
	

	@Override
	public void deleteBook(int bookId) {
		for (int i = 0; i < count; i++) {
			if(bookId==books[i].getbookId()) {
				for(int j=i;j<count-1;j++) {//j=2  3
					books[j]=books[j+1];
				}
				books[count-1]=null;
				count--;
				return;
			}
		}
		// TODO Auto-generated method stub
		
	}

	@Override
	public void FindBookById(int bookId) {
		System.out.println("===================================");
		System.out.println("request for finding a book by id");
		boolean flag = false;
		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getbookId()) {
				books[i].displayBook();
				flag = true;
				return;
			}
		}
		if (!flag) {
			System.out.println(" book not found please provide valid bookID");
		}

		System.out.println("===================================");
	}
		// TODO Auto-generated method stub
		
	

	@Override
	public void FindAllBooks() {
		System.out.println("===================================");

		System.out.println("request for diaplay all books");
		for (int i = 0; i < count; i++) {
			Book book = books[i];
			book.displayBook();
		}
		System.out.println("===================================");

	}


		// TODO Auto-generated method stub
		
	}




	

	

	
	
		

	