import java.time.LocalDate;

public class Book {
    private String title;
    private int publishingYear;
    private Author nameAuthor;

    public Book(String title, int publishingYear, Author nameAuthor) {
        this.title = title;
        this.publishingYear = publishingYear;
        this.nameAuthor = nameAuthor;
    }

    public String getTitle() {
        return title;
    }

    public void setPublishingYear(int publishingYear) {
        int currentYear = LocalDate.now().getYear();
        if (publishingYear < 1800 || publishingYear > currentYear) {
            System.out.println("Invalid publishing year" + publishingYear);
            return;
        }
        this.publishingYear = publishingYear;
    }

    public int getPublishingYear() {
        return publishingYear;
    }

    public Author getNameAuthor() {
        return nameAuthor;
    }
}
