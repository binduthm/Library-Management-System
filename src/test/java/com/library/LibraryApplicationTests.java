package com.library;

import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.rmi.LibraryRemoteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class LibraryApplicationTests {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private LibraryRemoteService libraryRemoteService;

    @Test
    void contextLoads() {
        // Simple context validation
        assertThat(bookRepository).isNotNull();
        assertThat(libraryRemoteService).isNotNull();
    }

    @Test
    void testJdbcRepositoryInsertion() {
        int initialCount = bookRepository.findAll().size();
        bookRepository.save(new Book(null, "Test Book", "Test Author", "12345", true));
        int newCount = bookRepository.findAll().size();

        assertThat(newCount).isEqualTo(initialCount + 1);
    }

    @Test
    void testRmiServiceExecution() throws Exception {
        String info = libraryRemoteService.getLibraryInfo();
        assertThat(info).contains("RMI");

        int rmiBooks = libraryRemoteService.getTotalBooks();
        assertThat(rmiBooks).isGreaterThan(0);
    }
}
