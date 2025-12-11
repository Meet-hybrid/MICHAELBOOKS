package data.models;

import data.repositories.BooksRepositoryImpl;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BooksTest {

    BooksRepositoryImpl bookRepositories;

    @Before
    public void setUp() {
        bookRepositories = new BooksRepositoryImpl();
    }

    @Test
    public void newRepository_ShouldBeEmpty() {
        assertEquals(0, bookRepositories.getCount());
    }

    @Test
    public void saveBook_CountShouldIncrease() {
        Books book = new Books();
        bookRepositories.save(book);
        assertEquals(1, bookRepositories.getCount());
    }

    @Test
    public void saveBook_ShouldAssignId() {
        Books book = new Books();
        assertEquals(0, bookRepositories.getCount());
        bookRepositories.save(book);
        assertEquals(1, bookRepositories.getCount());

        assertEquals(1,book.getId());
    }

    @Test
    public void saveOneBook_FindAnotherId_ReturnsNull() {
        Books book = new Books();
        bookRepositories.save(book);

        assertNull(bookRepositories.findById(999));
    }

    @Test
    public void saveBook_ShouldReturnSavedBook() {
        Books book = new Books();
        Books savedBook = bookRepositories.save(book);

        assertEquals(book, savedBook);
    }

    @Test
    public void saveBook_FindById_ShouldReturnSameBook() {
        Books book = new Books();
        book.setBookName("Things Fall Apart");
        book.setBookAuthor("Chinua Achebe");
        book.setQuantity(10);

        bookRepositories.save(book);

        Books found = bookRepositories.findById(book.getId());
        assertEquals(book, found);
    }

    @Test
    public void savingThreeBooks_ShouldHaveCountThree() {
        bookRepositories.save(new Books());
        bookRepositories.save(new Books());
        bookRepositories.save(new Books());

        assertEquals(3, bookRepositories.getCount());
    }

    @Test
    public void existsById_ShouldReturnTrue_WhenBookExists() {
        Books book = new Books();
        bookRepositories.save(book);

        assertTrue(bookRepositories.existsById(book.getId()));
    }

    @Test
    public void deleteById_ShouldReduceCount() {
        Books book = new Books();
        bookRepositories.save(book);

        assertEquals(1, bookRepositories.getCount());

        bookRepositories.deleteById(book.getId());
        assertEquals(0, bookRepositories.getCount());
    }

    @Test
    public void deleteAll_ShouldClearRepository() {
        bookRepositories.save(new Books());
        bookRepositories.save(new Books());
        bookRepositories.save(new Books());

        bookRepositories.deleteAll();

        assertEquals(0, bookRepositories.getCount());
    }

    @Test
    public void updateBook_ShouldModifyBookFields() {
        // Save original book
        Books book = new Books();
        book.setBookName("Things Fall Apart");
        book.setBookAuthor("Chinua Achebe");
        book.setQuantity(10);
        bookRepositories.save(book);

        // Perform update
        Books updated = bookRepositories.updateBook(
                book.getId(),
                "Things Fell Apart",
                "Chinua Achebe",
                5
        );

        assertEquals("Things Fell Apart", updated.getBookName());
        assertEquals("Chinua Achebe", updated.getBookAuthor());
        assertEquals(5, updated.getQuantity());
    }
}
