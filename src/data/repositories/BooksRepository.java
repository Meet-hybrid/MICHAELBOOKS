package data.repositories;

import data.models.Books;

public interface
BooksRepository {

    long count();

    int getCount();

    Books save(Books book);

    Books findById(int id);

    boolean existsById(int id);

    int deleteById(int id);

    void deleteAll();

    Books updateBook(int id, String newTitle, String newAuthor, int newQuantity);
}
