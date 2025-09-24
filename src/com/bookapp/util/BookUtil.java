package com.bookapp.util;

import java.util.Arrays;
import java.util.List;

import com.bookapp.model.Book;

public class BookUtil {
	
	public static List<Book> ShowBooks(){
		return Arrays.asList( 
				new Book("Java",1, "David", 2000,"Tech"),
				  new Book("JSP",2, "Miller", 3000,"JSP Tech"),
				  new Book("HTML",3, "Kesava", 2500,"Web"),
				  new Book("CSS",4, "Vinod", 2800,"Web"),
				  new Book("GenericAI",5, "Madhan", 4500,"AITech") );
		
	}
	
	

}
