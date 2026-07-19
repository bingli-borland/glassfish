/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package database;

import exception.*;
import java.util.List;
import cart.*;


public class BookDB {
    private String bookId = "0";
    private BookDBAO database = null;

    public BookDB() {
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setDatabase(BookDBAO database) {
        this.database = database;
    }

    public BookDetails getBookDetails() throws BookNotFoundException {
        return (BookDetails) database.getBookDetails(bookId);
    }

    public List getBooks() throws BooksNotFoundException {
        return database.getBooks();
    }

    public void buyBooks(ShoppingCart cart) throws OrderException {
        database.buyBooks(cart);
    }
}
