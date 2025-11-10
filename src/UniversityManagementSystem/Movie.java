package UniversityManagementSystem;

public class Movie {
    private String title;
    private String genre;
    private int year;

    public Movie(String title, String genre, int year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Movie : "+title+" Genre : "+genre+" Year : "+year;
    }
}
