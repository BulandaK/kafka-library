package com.mpie.service2.service;

import com.mpie.service2.mapper.BookMapper;
import com.mpie.service2.model.Book;
import com.mpie.service2.model.BookDto;
import com.mpie.service2.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RentedBookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @RetryableTopic(attempts = "2")
    @KafkaListener(topics = "rented-books", groupId = "book-rented-group")
    void listen(Book bookRented) {
        if (true) {
            throw new IllegalArgumentException();
        }
        saveBook(bookRented);
    }

    @KafkaListener(topics = "returned-books", groupId = "book-returned-group")
    void onBookReturn(Book bookReturned) {
        saveBook(bookReturned);
    }

    public List<BookDto> getRentedBooks(Pageable pageable) {
        return bookMapper.toDtos(bookRepository.findAll(pageable).getContent());
    }

    private void saveBook(Book bookRented) {
        bookRepository.findById(bookRented.getIsbn()).ifPresentOrElse(
                book -> {
                    book.setBorrower(bookRented.getBorrower());
                    bookRepository.save(book);
                },
                () -> bookRepository.save(bookRented)
        );
    }

    @Scheduled(fixedDelay = 1000)
    void processFailedEvents() {

    }

}
