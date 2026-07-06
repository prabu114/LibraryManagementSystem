package com.library;

import java.sql.*;
import com.library.database.DatabaseConnection;
import java.time.*;
import java.util.ArrayList;

import java.time.temporal.ChronoUnit;

public class LibraryService {
	ArrayList<Book> books = new ArrayList<>();

	public void searchBook(String title) {

	    for(Book b : books) {

	        if(b.getTitle()
	             .equalsIgnoreCase(title)) {

	            System.out.println(
	                b.getBookId() + " " +
	                b.getTitle());
	        }
	    }
	}
	

	public double calculateFine(LocalDate issueDate,
	                            LocalDate returnDate) {

	    long days =
	        ChronoUnit.DAYS.between(issueDate,
	                                returnDate);

	    if(days > 7)
	        return (days - 7) * 5;

	    return 0;
	}
	public void issueBook(int bookId, int memberId) {

	    try {
	        Connection con = DatabaseConnection.getConnection();

	        String sql =
	        "INSERT INTO issue_records(book_id,member_id,issue_date)"
	        + " VALUES(?,?,CURDATE())";

	        PreparedStatement ps =
	            con.prepareStatement(sql);

	        ps.setInt(1, bookId);
	        ps.setInt(2, memberId);

	        ps.executeUpdate();

	        Statement st = con.createStatement();

	        st.executeUpdate(
	        "UPDATE books SET available=false "
	        + "WHERE book_id=" + bookId);

	        System.out.println("Book Issued");

	        con.close();

	    } catch(Exception e) {
	        System.out.println(e);
	    }
	}

	public void addBook(Book book) {

	    books.add(book);

	    System.out.println("\n==================================");
	    System.out.println("    BOOK ADDED SUCCESSFULLY");
	    System.out.println("==================================");

	    System.out.println("Book ID      : " + book.getBookId());
	    System.out.println("Book Name    : " + book.getTitle());
	    System.out.println("Author Name  : " + book.getAuthor());

	    if(book.isAvailable()) {
	        System.out.println("Status       : Available");
	    } else {
	        System.out.println("Status       : Issued");
	    }

	    System.out.println("==================================");
	}
}