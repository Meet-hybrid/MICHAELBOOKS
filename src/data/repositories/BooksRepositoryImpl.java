package data.repositories;

import data.models.Books;

import java.util.ArrayList;
import java.util.List;

public class BooksRepositoryImpl implements BooksRepository {

    private final List<Books> bookList = new ArrayList<>();
    private int currentId;

    @Override
    public long count() {
        return getCount();
    }

    @Override
    public int getCount() {
        return bookList.size();
    }

    @Override
    public Books save(Books book) {
        currentId++;
        book.setId(currentId);
        System.out.print(book.getId());
        bookList.add(book);
        return book;
    }

    @Override
    public Books findById(int id) {
        for (Books book : bookList) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    @Override
    public boolean existsById(int id) {
        return findById(id) != null;
    }

    @Override
    public int deleteById(int id) {
        Books book = findById(id);
        if (book != null) {
            bookList.remove(book);
        }
        return bookList.size();
    }

    @Override
    public void deleteAll() {
        bookList.clear();
    }

    @Override
    public Books updateBook(int id, String newTitle, String newAuthor, int newQuantity) {
        Books book = findById(id);

        if (book == null) return null;

        book.setBookName(newTitle);
        book.setBookAuthor(newAuthor);
        book.setQuantity(newQuantity);

        return book;
    }
}
