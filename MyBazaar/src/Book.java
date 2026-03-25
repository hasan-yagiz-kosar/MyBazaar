public class Book extends OfficeSupplies {
    private String publisher;
    private String author;
    private int pages;

    public Book(double price, String releaseYear, String coverTitle, String publisher, String author, int pages) {
        super(price, releaseYear, coverTitle);
        this.publisher = publisher;
        this.author = author;
        this.pages = pages;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: Book\nItem ID: " + id + "\nPrice: " + price + " $\nRelease Date: " + releaseYear + "\nTitle: " + coverTitle + "\nPublisher: " + publisher + "\nAuthor: " + author + "\nPage: " + pages + " pages\n---------------------------------";
    }
}