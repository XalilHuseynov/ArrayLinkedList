package UniversityManagementSystem;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class UniversityMain {
    public static void main(String[] args) {
        Scanner input=  new Scanner(System.in);

        Movie movie1 = new Movie("Red notice", "Action", 2020);
        Movie movie2 = new Movie("Unorthodox", "Documentary", 2015);
        Movie movie3 = new Movie("Pirates", "Action", 2024);

        Book book1 = new Book("Apple","Brake Bronte",2019);
        Book book2 = new Book("Sapiens","Yuval Erd",2014);
        Book book3 = new Book("The witch","Lager",2017);

        Student studentRauf = new Student("Rauf",85);
        Student studentFarid = new Student("Farid",94);
        Student studentAlmaz = new Student("Almaz",75);

        studentFarid.addBook(book1);
        studentFarid.addMovie(movie1);

        studentRauf.addBook(book2);
        studentRauf.addMovie(movie2);

        studentAlmaz.addMovie(movie3);
        studentAlmaz.addBook(book3);

        ArrayList<Student> students= new ArrayList<>();

        University university = new University(students);

        university.addStudent(studentRauf);
        university.addStudent(studentAlmaz);
        university.addStudent(studentFarid);

        System.out.println("Print all students: \n");
        university.printAllStudents();

        try {
            System.out.print("Enter name for search : ");
            String findName = input.nextLine();
            university.findStudentByName(findName);
        }catch (NoSuchElementException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println("General exception : "+e.getMessage());
        }finally {
            System.out.println("Program still running");
        }





    }
}
