package com.mpie.service1.mapper;

import com.mpie.service1.model.Book;
import com.mpie.service1.model.BookDto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-20T13:11:38+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public Book toEntity(BookDto bookDto) {
        if ( bookDto == null ) {
            return null;
        }

        String borrower = null;
        String isbn = null;
        String author = null;
        String title = null;
        String category = null;

        borrower = bookDto.borrower();
        isbn = bookDto.isbn();
        author = bookDto.author();
        title = bookDto.title();
        category = bookDto.category();

        Book book = new Book( isbn, author, title, category, borrower );

        return book;
    }

    @Override
    public BookDto toDto(Book book) {
        if ( book == null ) {
            return null;
        }

        String isbn = null;
        String author = null;
        String title = null;
        String category = null;
        String borrower = null;

        isbn = book.getIsbn();
        author = book.getAuthor();
        title = book.getTitle();
        category = book.getCategory();
        borrower = book.getBorrower();

        BookDto bookDto = new BookDto( isbn, author, title, category, borrower );

        return bookDto;
    }

    @Override
    public List<BookDto> toDtos(List<Book> book) {
        if ( book == null ) {
            return null;
        }

        List<BookDto> list = new ArrayList<BookDto>( book.size() );
        for ( Book book1 : book ) {
            list.add( toDto( book1 ) );
        }

        return list;
    }
}
