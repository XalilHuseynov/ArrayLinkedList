package UniversityManagementSystem;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class University {
    private ArrayList<Student> students;

    public University(ArrayList<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public void findStudentByName(String name) throws NoSuchElementException {
        boolean isFound= false;
        for (Student student : students){
            if(student.getName().equalsIgnoreCase(name)){
                System.out.println("\nThis student exists in University System");
                isFound=true;
                break;
            }
        }
        if(!isFound){
            throw new NoSuchElementException("\n"+name+" does not exist in system");

        }
    }

    public void printAllStudents(){
        for(Student student : students){
            student.printInfo();
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return students+"\n";
    }
}
