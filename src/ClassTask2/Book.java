package ClassTask2;

public class Book {
    private String title;
    private String author;
    private int year;

    public String getTitle() {
        return title;
    }
    public void bookInfo(){
        System.out.println("Title : "+title+" Author : "+author+" Year : "+year);
    }
    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
}
