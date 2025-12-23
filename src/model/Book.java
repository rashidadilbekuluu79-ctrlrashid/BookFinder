package model;
import Enums.Genre;

import java.time.LocalDate;

public class Book {
   private Long id;
   private String bookName;
   private int price;
   private Genre genre;
   private LocalDate createDate;

    public Book() {
    }

    public Book(Long id, String bookName, int price, Genre genre, LocalDate createDate) {
        this.id = id;
        this.bookName = bookName;
        this.price = price;
        this.genre = genre;
        this.createDate = createDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    @Override
    public String toString() {
        return "Book " +
                "\nid= " + id +
                "\nbookName= " + bookName +
                "\nprice= " + price +
                "\ngenre= " + genre +
                "\ncreateDate= " + createDate +"\n";
    }
}
