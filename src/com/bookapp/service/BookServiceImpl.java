package com.bookapp.service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import java.util.stream.Collectors;

import com.bookapp.exception.BookNotFoundException;
import com.bookapp.model.Book;
import com.bookapp.util.BookUtil;

public class BookServiceImpl implements IBookService {

	List<Book> books= BookUtil.ShowBooks();
	@Override
	public List<Book> getAllAooks() {
		
		Collections.sort(books,Comparator.comparing(Book::getTitle));
		return books;
	}

	@Override
	public List<Book> getByAuthor(String author) throws BookNotFoundException {
		// TODO Auto-generated method stub
		
		List<Book> booksbyAuthor = books.stream()
											.filter(book->book.getAuthor().equalsIgnoreCase(author))
											.collect(Collectors.toList());
		
		
		return Optional.of(booksbyAuthor)
				.filter(list->!list.isEmpty())
				.orElseThrow(()->new BookNotFoundException("No Such type of Author is found"+author));
		
			}

	@Override
	public List<Book> getByCategoryLessPrice(String category, double price) throws BookNotFoundException {
		List<Book> booksbycategorylessprice = books.stream()
												.filter(book->book.getCategory().equalsIgnoreCase(category))
												.filter(book -> book.getPrice() < price)
									            .collect(Collectors.toList());
		return  Optional.of(booksbycategorylessprice).filter(list->!list.isEmpty())
				.orElseThrow(()->new BookNotFoundException("None of the book is available based on your "+ price +" and "+ category ));
	}

	@Override
	public Book getById(int bookId) throws BookNotFoundException {
		return books.stream()
	            .filter(book -> book.getBookId() == bookId)
	            .findFirst()
	            .orElseThrow(() -> new BookNotFoundException("No book found with ID  " + bookId));
	}

	@Override
	public List<Book> getByTitleContains(String title) throws BookNotFoundException {
		List<Book> booksbytitle = books.stream()
	            .filter(book -> book.getTitle().equalsIgnoreCase(title)).collect(Collectors.toList());
	return	 Optional.of(booksbytitle).filter(list->!list.isEmpty())
			.orElseThrow(()->new BookNotFoundException("None of the book is available based on your "+  title ));
}

}
