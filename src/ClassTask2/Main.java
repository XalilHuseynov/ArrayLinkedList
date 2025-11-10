package ClassTask2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Sefiller","Xalil",2021);
        Book book2 = new Book("Milyoncular","Farid",2018);
        Book book3 = new Book("Texnologiya","Eldar",2024);
        Book book4 = new Book("Turkiye","Elnur",2024);
        Book book5 = new Book("Azerbaycan","Mazahir",2014);

        ArrayList<Book> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);
        books.add(book3);

        Library library = new Library(books);
        library.printAllBooks();
        library.addBook(book4);
        library.addBook(book5);

        System.out.println("\nAfter add : ");
        library.printAllBooks();


        System.out.println("\nAfter remove : ");
        library.removeBookByTitle("Texnologiya");
        library.printAllBooks();




    }
}
