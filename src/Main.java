import Enums.Genre;
import model.Book;
import model.Library;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book(1L,"Гарри Поттер",500, Genre.FANTASY, LocalDate.of(1997, 6, 26));

        Book book2 = new Book(2L,"Шерлок Холмс",450,Genre.DETECTIVE,LocalDate.of(1887, 1, 1));

        Book book3 = new Book(3L,"Война и мир",700,Genre.HISTORY,LocalDate.of(1869, 1, 1));

        Book book4 = new Book(4L,"Метро 2033",400,Genre.FANTASY,LocalDate.of(2005, 1, 1));

        Book book5 = new Book(5L,"Мастер и Маргарита",600,Genre.DRAMA,LocalDate.of(1967, 1, 1));

        Book[] books1 = {book1,book4};
        Book[] books2 = {book2,book5};
        Book[] books3 = {book3};

        Library library1 = new Library(1L,"Бишкекская Центральная","ул. Чуй 123",books1);

        Library library2 = new Library(2L,"Городская","ул. Исанова, 78",books2);

        Library library3 = new Library(3L,"Национальная","ул. Абдрахманова 208",books3);

        Library[] libraries = {library1,library2,library3};

        try {
            System.out.print("Напишите id Библиотеки чтобы найти книгу; ");
            int libraryId = new Scanner(System.in).nextInt();

            Book[] books = getBooksByLibraryId(libraryId,libraries).getBooks();

            if (books != null) {
                for (Book b : books) {
                    System.out.println(b);
                }
            } else {
                System.out.println("Библиотека не найдена! ");
            }
        }catch (NullPointerException e){
            System.out.println("в библиотеке не найден книги! ");
        }catch (InputMismatchException e) {
            System.out.println("Ошыпка ведите число!");
        }
    }
    public static Library getBooksByLibraryId(long libraryId,Library[] libraries){
        for (Library library: libraries){
            if (library.getId()==libraryId){
                return library;
            }
        }
        return null;
    }
}
