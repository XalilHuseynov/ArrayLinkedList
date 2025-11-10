package UniversityManagementSystem;

import java.util.ArrayList;

public class Student {
    private String name;
    private int grade;
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Movie> movies = new ArrayList<>();

    public String getName() {
        return name;
    }

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public void addBook(Book book){
        books.add(book);
    }

    public void addMovie(Movie movie){
        movies.add(movie);
    }

    public void printBooks(){
        for (Book book : books){
            System.out.println(book);
        }
    }
    public void printMovies(){
        for(Movie movie : movies){
            System.out.println(movie);
        }
    }

    public void printInfo(){
        System.out.println("Student's name : "+name+", Grade : "+grade);
        System.out.println("Books : ");
        printBooks();
        System.out.println("Movies : ");
        printMovies();
    }



}
