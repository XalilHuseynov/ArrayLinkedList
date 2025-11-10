package ClassTask2;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> shelves;

    public Library(ArrayList<Book> shelves) {
        this.shelves = shelves;
    }

    public void addBook(Book book){
        shelves.add(book);
    }
    public void removeBookByTitle(String title){
        boolean isFound=false;
        for (int i = 0; i < shelves.size(); i++) {
            if(shelves.get(i).getTitle().equalsIgnoreCase(title)){
                shelves.remove(i);
                isFound=true;
            }
        }
        if(!isFound){
            System.out.println("Remove is not successful... There is no such title");
        }


    }
    public void printAllBooks(){
        for(Book book : shelves){
            if(book==null){
                System.out.println("NUll");
            }else{
                book.bookInfo();
            }
        }
    }





}
