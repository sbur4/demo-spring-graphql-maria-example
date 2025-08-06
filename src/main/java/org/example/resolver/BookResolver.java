package org.example.resolver;

import lombok.RequiredArgsConstructor;
import org.example.model.Book;
import org.example.repository.BookRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class BookResolver {

    private final BookRepository bookRepository;

    // http://localhost:8181/graphql
//    query {
//        allBooks {
//            id
//                    title
//            author
//                    pages
//        }
//    }
    @QueryMapping
    public Iterable<Book> allBooks() {
        return bookRepository.findAll();
    }

//    query {
//        bookById(id: 1) {
//            title
//                    author
//        }
//    }
    @QueryMapping
    public Book bookById(@Argument Long id) {
        return bookRepository.findById(id).orElse(null);
    }

//    mutation {
//        addBook(title: "New Book", author: "John Doe", pages: 300) {
//            id
//                    title
//        }
//    }
    @MutationMapping
    public Book addBook(
            @Argument String title,
            @Argument String author,
            @Argument int pages) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPages(pages);
        return bookRepository.save(book);
    }
}
