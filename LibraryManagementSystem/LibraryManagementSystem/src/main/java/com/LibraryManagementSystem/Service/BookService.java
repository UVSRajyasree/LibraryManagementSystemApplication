package com.LibraryManagementSystem.Service;

import com.LibraryManagementSystem.Dto.BookDao;
import com.LibraryManagementSystem.Dto.UserDao;
import com.LibraryManagementSystem.Entity.Book;
import com.LibraryManagementSystem.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BookDao bookDao;

    @Autowired
    UserDao userDao;

    public List<Book> getAllBooks(){
        return bookDao.findAll();
    }

    public Book findById(Long id){
        return bookDao.findById(id).orElse(null);
    }

    public Book save(Book book){
        return bookDao.save(book);
    }

    public void deleteById(Long id){
        bookDao.deleteById(id);
    }

    public Book updateBook(Long id, Book book){
        //Check id Book Exists
        Book existingBook = bookDao.findById(id).orElseThrow(()->new RuntimeException("Book not found with id " + id));

        //UpdateFields
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setBorrowed(book.isBorrowed());
        existingBook.setBorrowedBy(book.getBorrowedBy());


        return bookDao.save(existingBook);
    }

    //BorrowBook
    public Book borrowBook(Long bookId, Long userId){
        Book book = findById(bookId);
        User user = userDao.findById(userId).orElse(null);

        if(book!= null && !book.isBorrowed() && user!=null){
            book.setBorrowedBy(user);
            book.setBorrowed(true);
            return save(book);
        }

        return null;
    }


    public Book returnBook(Long bookId){
        Book book = findById(bookId);
        if(book !=null && book.isBorrowed()){
            book.setBorrowedBy(null);
            book.setBorrowed(false);
            return save(book);
        }

        return null;
    }
}
