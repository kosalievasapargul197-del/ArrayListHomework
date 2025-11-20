package Service;

import DataBaza.DataBaza;
import models.Book;
import models.Library;

import java.util.List;

public class BookServiceImpl implements BookService {
    @Override
    public Book createBook(long libraryId, Book book) {
        for(Library l : DataBaza.libraries){
            if(l.getId() == libraryId){
                l.getBooks().add(book);
                DataBaza.books.add(book);
                return book;
            }
        }
        System.out.println("Библиотека с id " + libraryId + " не найден");
        return null;
    }

    @Override
    public List<Book> getAllBook(long libraryId) {
        for(Library l : DataBaza.libraries){
            if(l.getId() == libraryId){
                return l.getBooks();
            }
        }
        return null;
    }

    @Override
    public Book getBookById(long libraryId, long bookId) {
        if(bookId <= 0 )
            System.out.println("Ошибка: id должен быть больше нуля");

        for(Library l : DataBaza.libraries ){
            if(l.getId()== libraryId){
                for(Book b : l.getBooks()){
                    if(b.getId()== bookId){
                        return b;
                    }
                }
                System.out.println("Книга с id " + bookId + " в библиотеке " + libraryId + " не найдена!");
            }
        }
        System.out.println("Библиотека с id " + libraryId + " не найден!");
        return null;
    }

    @Override
    public String deleteBook(long libraryId, long bookId) {
        for(Library l : DataBaza.libraries){
            if(l.getId() == libraryId){
                boolean delete = l.getBooks().removeIf(book -> book.getId() == bookId);
                DataBaza.books.removeIf(book -> book.getId() == bookId);

                if(delete){
                    String er = "Книга с id " + bookId + " удалена из библиотеки " + libraryId;
                    return er;
                }
            }else {
                String er = "Книга с таким id не найдена в библиотеке!";
                return er;
            }
        }
        System.out.println("Библиотека с id " + libraryId + " не найден");
        return "";
    }

    @Override
    public void clearBookByLibraryId(long libraryId, long book) {
        for (Library l : DataBaza.libraries){
            if(l.getId() == libraryId){
                System.out.println("Все книги в библиотеке " + libraryId + " удалены");
                l.getBooks().clear();
            }
        }

    }
}
