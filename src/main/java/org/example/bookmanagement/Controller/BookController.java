package org.example.bookmanagement.Controller;

import org.example.bookmanagement.DTO.BookRequestDTO;
import org.example.bookmanagement.DTO.BookResponseDTO;
import org.example.bookmanagement.Entity.Book;
import org.example.bookmanagement.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {

        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity<String> addBook(@RequestBody BookRequestDTO bookDTO) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setGenre(bookDTO.getGenre());

        bookService.addBook(book);

        return ResponseEntity.ok("Book was added successfully");
    }

    private BookResponseDTO mapToResponseDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setAuthor(book.getAuthor());
        dto.setGenre(book.getGenre());
        return dto;
    }
//
//    @GetMapping("/{bookName}")
//    public ResponseEntity<BookResponseDTO> getBookByName(@PathVariable String bookName) {
//        Book book = bookService.getBookName(bookName);
//        BookResponseDTO response = mapToResponseDTO(book);
//        return ResponseEntity.ok(response);
//    }

    @GetMapping
    public ResponseEntity<List<BookResponseDTO>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        List<BookResponseDTO> dtoList = books.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}