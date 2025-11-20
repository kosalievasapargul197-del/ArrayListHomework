package Service;

import models.Book;

import java.util.List;

public interface BookService {
    Book createBook (long libraryId, Book book);
    List<Book>getAllBook(long libraryId);
    Book getBookById (long libraryId, long bookId);
    String deleteBook(long libraryId, long bookId);
    void clearBookByLibraryId(long libraryId, long book);


}
