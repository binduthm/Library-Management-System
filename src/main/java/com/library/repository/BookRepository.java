package com.library.repository;

import com.library.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Book> rowMapper = (rs, rowNum) -> new Book(
            rs.getLong("id"),
            rs.getString("title"),
            rs.getString("author"),
            rs.getString("isbn"),
            rs.getBoolean("available"));

    public List<Book> findAll() {
        return jdbcTemplate.query("SELECT * FROM books", rowMapper);
    }

    public Book findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM books WHERE id = ?", rowMapper, id);
    }

    public int save(Book book) {
        return jdbcTemplate.update(
                "INSERT INTO books (title, author, isbn, available) VALUES (?, ?, ?, ?)",
                book.getTitle(), book.getAuthor(), book.getIsbn(), book.isAvailable());
    }

    public int updateAvailability(Long id, boolean available) {
        return jdbcTemplate.update("UPDATE books SET available = ? WHERE id = ?", available, id);
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM books WHERE id = ?", id);
    }
}
