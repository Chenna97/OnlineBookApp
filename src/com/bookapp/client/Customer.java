package com.bookapp.client;

import java.util.List;
import java.util.Scanner;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;
import com.bookapp.service.BookServiceImpl;
import com.bookapp.service.IBookService;

public class Customer {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		
		IBookService ibservice = new BookServiceImpl();
		
		List<Book> books	=ibservice.getAllAooks();
		System.out.println(books);
	
		
		System.out.println("Enter the Author name to get bookdetails");
		String author =sc.next();
		try {
			List<Book> booksbyAuthor=ibservice.getByAuthor(author);
			System.out.println(booksbyAuthor);
			
		} catch (BookNotFoundException e) {
			e.getMessage();
		}
		System.out.println("Enter the Category and price  details to get bookdetails");
		String category =sc.next();
		double price = sc.nextDouble();
		try {
			List<Book> booksbycategorylessprice = ibservice.getByCategoryLessPrice(category, price);
			System.out.println(booksbycategorylessprice);
		} catch (BookNotFoundException e) {
			// TODO Auto-generated catch block
			e.getMessage();
		}
		System.out.println("Enter the Books in the range from 1 to 5 to get bookdetails");
		int bookid=sc.nextInt();
		try {
			Book bookbyId = ibservice.getById(bookid);
			System.out.println(bookbyId);
		} catch (BookNotFoundException e) {
			// TODO Auto-generated catch block
			e.getMessage();
		}
		
		System.out.println("Enter the Title  details to get bookdetails");
		
		String title =sc.next();
		
		try {
			List<Book> bookbytile = ibservice.getByTitleContains(title);
			System.out.println(bookbytile);
		} catch (BookNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
sc.close();
	}

}
