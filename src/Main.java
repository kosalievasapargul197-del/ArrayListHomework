import GENDER.Gender;
import GENDER.Genre;
import Service.*;
import models.Book;
import models.Library;
import models.Reader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        LibraryService libraryService = new LibraryServiceImpl();
        BookService bookService = new BookServiceImpl();
        ReaderService readerService = new ReadServiceImpl();
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("""
                    ==== Menu ====
                    1. Добавить библиотеки
                    2. Показать все библиотеки
                    3. Найти библиотеку по ID
                    4. Обновить библиотеку
                    5. Удалить библиотеку
                    6. Добавить книгу в библиотеку
                    7. Показать все книги библиотеки
                    8. Найти книгу по ID
                    9. Удалить книгу
                    10. Очистить книги библиотеки
                    11. Добавить читателя
                    12. Показать всех читателей
                    13. Найти читателя по ID
                    14. Обновить читателя
                    15. Добавить читателя в библиотеку
                    """);
            System.out.println("Выберите действие: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case  1-> {
                    System.out.println("Введите айди библтотеки: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите имя библиотеки: ");
                    String name = scanner.nextLine();
                    System.out.println("Введите адресс библиотеки: ");
                    String address = scanner.nextLine();
                    Library l = new Library(id, name, address, new ArrayList<>(),new ArrayList<>());
                    List<Library> libraries = List.of(l);
                    libraryService.createLibrary(libraries);
                    System.out.println("Библиотека добавлена!");
                    System.out.println(libraries);
                }
                case 2 -> System.out.println(libraryService.getAllLibrary());
                case 3 -> {
                    System.out.println("Введите id библиотеки: ");
                    long id = scanner.nextLong();
                    System.out.println(libraryService.getLibraryById(id));
                }
                case 4 -> {
                    System.out.println("Введите id библиотеки для обновления: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите новое иям библиотеки: ");
                    String newName = scanner.nextLine();
                    System.out.println("Введите новый адресс библиотеки:");
                    String newAddress = scanner.nextLine();
                    Library newLibrary = new Library(id, newName,newAddress,new ArrayList<>(),new ArrayList<>());
                    System.out.println("Библиотека обнавлён:");
                    libraryService.updateLibrary(id,newLibrary);
                    System.out.println(newLibrary);
                }
                case 5 -> {
                    System.out.println("Введите id библиотеки для удаления: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    libraryService.deleteLibrary(id);
                }
                case 6 -> {
                    System.out.println("Введите id библиотеки чтобы добавить книгу:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите айди книги:");
                    long bookId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите имя книги:");
                    String bookName = scanner.nextLine();
                    System.out.println("Введите автор книги:" );
                    String bookAuthor = scanner.nextLine();
                    System.out.println("Введите жанр книги:" +  Arrays.toString(Genre.values()));
                    String bookGenre = scanner.nextLine().toUpperCase();
                    Genre genre;
                    try {
                        genre = Genre.valueOf(bookGenre);
                    }catch (Exception e){
                        break;
                    }
                    Book book = new Book(bookId,bookName,bookAuthor,genre);
                    bookService.createBook(id,book);
                    System.out.println("Книга добавлена: ");
                    System.out.println(book);

                }
                case 7 -> {
                    System.out.println("Введите id библиотеки:");
                    long idlib = scanner.nextLong();
                    scanner.nextLine();
                    List<Book> books = bookService.getAllBook(idlib);
                    System.out.println("Все книги в библиотеке" + idlib + ":");
                    System.out.println(books);
                }
                case 8 -> {
                    System.out.println("Введите айди библиотеки чтобы найти книгу:");
                    long idlib = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите айди книги:");
                    long idBook = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(bookService.getBookById(idlib,idBook));
                }
                case 9-> {
                    System.out.println("Введите айди библиотеки чтобы удалить книгу:");
                    long idlib = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите айди книги:");
                    long idBook = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(bookService.deleteBook(idlib,idBook));
                }
                case 10 -> {
                    System.out.println("Введите айди библиотеки для очистки всех книг:");
                    long idlib = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите айди книги:");
                    long idBook = scanner.nextLong();
                    scanner.nextLine();
                    bookService.clearBookByLibraryId(idlib,idBook);
                }
                case 11 -> {
                    System.out.println("Введите айди читателя:");
                    long idReader = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите имя:");
                    String nameReader = scanner.nextLine();
                    System.out.println("Введите email:");
                    String emailReader = scanner.nextLine();
                    System.out.println("Введите номер телефона:");
                    String numReader = scanner.nextLine();
                    System.out.println("Введите пол читателя:" + Arrays.toString(Gender.values()));
                    String genderReader = scanner.nextLine().toUpperCase();
                    Gender gender;
                    try {
                        gender = Gender.valueOf(genderReader);
                    }catch (Exception e){
                        break;
                    }
                    Reader reader = new Reader(idReader,nameReader,emailReader,numReader,gender);
                    readerService.saveReader(reader);
                }
                case 12 -> {
                    List<Reader> readers = readerService.getAllReaders();
                    System.out.println("Все читатели:");
                    System.out.println(readers);
                }
                case 13 -> {
                    System.out.println("Введите айди читателя: " );
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(readerService.getReaderById(id));
                }
                case 14 -> {
                    System.out.println("Введите айди читателя:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите имя:");
                    String newName = scanner.nextLine();
                    System.out.println("Введите email:");
                    String newEmail = scanner.nextLine();
                    System.out.println("Введите номер телефона:");
                    String newPhoneNum = scanner.nextLine();
                    System.out.println("Введите пол:" + Arrays.toString(Gender.values()).toUpperCase());
                    String newGender = scanner.nextLine().toUpperCase();
                    Gender gender;
                    try {
                        gender = Gender.valueOf(newGender);
                    }catch (Exception e){
                        break;
                    }
                    Reader newReader = new Reader(id,newName,newEmail,newPhoneNum,gender);
                    readerService.uodateReader(id,newReader);
                }
                case 15 ->{
                    System.out.println("Введите айди читателя:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите айди библиотеки:");
                    long idlib = scanner.nextLong();
                    scanner.nextLine();
                    readerService.assignReaderToLibrary(id,idlib);
                }

            }


        }


    }
}