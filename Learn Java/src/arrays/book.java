package arrays;
public class book {
    String title;
    String author;
    int price;
    public book(){}
    public book(String author, int price, String title) {
        this.author = author;
        this.price = price;
        this.title = title;
    }
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                '}';
    }
}


