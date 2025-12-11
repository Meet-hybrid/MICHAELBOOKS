package data.models;

public class Books {
    private  String bookName;
    private String bookAuthor;
    private String bookISBN;
    private int edition;
    private String bookDescription;
    private int quantity;
    private String pages;
    private int id;

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public String getBookISBN() {
        return bookISBN;
    }

    public void setBookISBN(String bookISBN) {
        this.bookISBN = bookISBN;
    }

    public String getEdition() {
        if(edition%10 == 1) return edition + "st" + "edition";
        if(edition%10 == 2) return edition + "st" + "edition";
        if(edition%10 == 3) return edition + "st" + "edition";
        return edition + "th"  + "edition";
    }

    public void setEdition(int edition) {
        this.edition = edition;
    }

    public String getBookDescription() {
        return bookDescription;
    }

    public void setBookDescription(String bookDescription) {
        this.bookDescription = bookDescription;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public int getId() {
        return id;
    }

    public void setId(int id){
    this.id =  id;

    }
}
