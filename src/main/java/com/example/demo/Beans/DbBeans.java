package com.example.demo.Beans;

import java.awt.print.Book;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DbBeans {

	@Autowired
	JdbcTemplate jdbcTemplate;

	public void addRecord() {

		String query = "INSERT INTO book(\r\n"
				+ "            id, \"bookName\", \"bookPrice\", \"publishDate\", book_name, book_price)\r\n"
				+ "    VALUES (104, 'helloJava', 1004, '2020-03-05', 'hellojava', 1004);";
		jdbcTemplate.execute(query);
	}

	public void getAllDetails() {
		String query = "select * from book";

		List<BookDetails> query2 = jdbcTemplate.query(query, new BeanPropertyRowMapper<BookDetails>(BookDetails.class));

//		for (BookDetails book : query2) {
//			System.out.println(book.getId());
//			System.out.println(book.getBookName());
//			System.out.println(book.getBookPrice());
//			System.out.println(book.getPublishDate());
//			System.out.println(book.getBook_name());
//			System.out.println(book.getBook_price());
//
//		}

		query2.forEach(bookDetails -> {
			System.out.println(bookDetails.getId());
			System.out.println(bookDetails.getBookName());
			System.out.println(bookDetails.getBookPrice());
			System.out.println(bookDetails.getPublishDate());
			System.out.println(bookDetails.getBook_name());
			System.out.println(bookDetails.getBook_price());

		});

	}

}
