package com.LibraryManagementSystem.Controller;

import com.LibraryManagementSystem.Entity.Book;
import com.LibraryManagementSystem.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("book")
public class BookController {

    @Autowired
    BookService bookService;

    //Get all books
    @GetMapping("getAll")
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    //GetBookById
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.findById(id);
    }

    //Add Book
    @PostMapping("/add")
    public Book addBook(@RequestBody Book book){
        return bookService.save(book);
    }

    //Delete Book
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id){
        bookService.deleteById(id);
    }

    //Update Book
    @PutMapping("/update/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book){
        return bookService.updateBook(id, book);
    }

    //Borrow Book
    @PostMapping("/{bookId}/borrow/{userId}")
    public ResponseEntity<?> borrowBook(@PathVariable Long userId, @PathVariable Long bookId){
        Book borrowedBook = bookService.borrowBook(bookId, userId);
        if(borrowedBook != null){
            return ResponseEntity.ok(borrowedBook);
        } else{
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message",  "Book is not found or Book is already borrowed or User not found" );
            return ResponseEntity.badRequest().body(errorResponse);
                    //.header("Message", "Book is not found or Book is already borrowed or User not found")
                    //.build();
        }
    }

    //Return Book
    @PostMapping("/return/{bookId}")
    public ResponseEntity<?> boorowBook(@PathVariable Long bookId){
        Book returnedBook = bookService.returnBook(bookId);
        if(returnedBook !=null){
            return ResponseEntity.ok(returnedBook);
        }else{
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Book is not borrowed or Book is not found");
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
