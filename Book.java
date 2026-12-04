public class Book extends LibraryItem {

    private String author;
    private int pages;

    public Book(String title, String author, int pages) {

        super(title);

        this.author = author;
        this.pages = pages;
    }

    public String getAuthor() {
        return author;
    }
    public int getPages() {
        return pages;
    }

    @Override
    public String getDetails() {
        return "Book: " +
                getTitle() +
                ", Author: " +
                author +
                ", Pages: " +
                pages;
    }
}