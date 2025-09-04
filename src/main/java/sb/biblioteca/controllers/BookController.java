package sb.biblioteca.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sb.biblioteca.entity.Book;
import sb.biblioteca.entity.Library;
import sb.biblioteca.repository.BookRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public List<Book> listBooks (){
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity findBookById (@PathVariable Integer id){
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (!optionalBook.isPresent()){
            return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(optionalBook.get());
    }

    @PostMapping
    public ResponseEntity<Book> saveBook (@Valid @RequestBody Book book){
        Book book1 = bookRepository.save(book);
        return new ResponseEntity<Book>(book1, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> editBook (@PathVariable Integer id, @Valid @RequestBody Book book) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (!optionalBook.isPresent()){
            return ResponseEntity.unprocessableEntity().build();
        }
        book.setId(optionalBook.get().getId());
        bookRepository.save(book);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Library> deleteBook (@PathVariable Integer id) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (!optionalBook.isPresent()){
            return ResponseEntity.unprocessableEntity().build();
        }
        bookRepository.delete(optionalBook.get());
        return ResponseEntity.noContent().build();
    }


}
