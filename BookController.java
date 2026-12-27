// BookController.java: the endpoints. Each method answers one kind of request to /api/books, and Spring turns
// what it gives back into JSON. A ResponseEntity is an answer with its status code: 200 OK, 201 Created,
// 204 No Content, 400 Bad Request or 404 Not Found.

package com.example.booklist;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {
    static final Sort BY_ID = Sort.by("id");

    private final BookRepository books;

    // Spring passes in the repository when it makes the controller.
    public BookController(BookRepository books) {
        this.books = books;
    }

    // GET /api/books: every book, by id. GET /api/books?author=narayan: the books whose author has that text.
    @GetMapping
    public List<Book> all(@RequestParam(name = "author", required = false) String author) {
        // TODO 1: give back books.findAll(BY_ID). Spring sends the list as a JSON array, with 200 OK.
        // (Leave author for TODO 7.)
        if (author != null && !author.isBlank()) {
    return books.findByAuthorContainingIgnoreCase(author.strip(), BY_ID);
}

return books.findAll(BY_ID);
    }

    // GET /api/books/7: book 7, or 404 Not Found when there is none.
    @GetMapping("/{id}")
    public ResponseEntity<Book> one(@PathVariable("id") Long id) {
        // TODO 2: books.findById(id) gives an Optional<Book>. Give back ResponseEntity.ok(book) when it holds
        // one, and ResponseEntity.notFound().build() when it is empty. In one line: map(ResponseEntity::ok) on
        // the Optional turns its book into an answer, and orElse(...) gives the answer for no book.
        return books.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/books: adds a book. 201 Created, with the new book and its address, or 400 Bad Request with
    // the problems.
    @PostMapping
    public ResponseEntity<?> add(@RequestBody BookRequest request) {
        // TODO 4: when request.problems() is not empty, give back
        //     ResponseEntity.badRequest().body(Map.of("errors", problems))
        // Otherwise save request.toBook() with books.save, which gives back the saved book with its new id,
        // and give back ResponseEntity.created(URI.create("/api/books/" + saved.getId())).body(saved).
        var problems = request.problems();

if (!problems.isEmpty()) {
    return ResponseEntity.badRequest().body(Map.of("errors", problems));
}

Book saved = books.save(request.toBook());

return ResponseEntity.created(
        URI.create("/api/books/" + saved.getId())
).body(saved);
    }

    // PUT /api/books/7: changes book 7. 200 OK with the changed book, 404 Not Found when there is no book 7,
    // or 400 Bad Request with the problems.
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody BookRequest request) {
        // TODO 5: find the book with books.findById(id), and give back 404 as in TODO 2 when there is none.
        // Then 400 with the problems, as in TODO 4. Otherwise call book.copyFrom(request.toBook()), save
        // the book, and give back ResponseEntity.ok with what save gave back.
        Optional<Book> found = books.findById(id);

if (found.isEmpty()) {
    return ResponseEntity.notFound().build();
}

var problems = request.problems();

if (!problems.isEmpty()) {
    return ResponseEntity.badRequest().body(Map.of("errors", problems));
}

Book book = found.get();
book.copyFrom(request.toBook());

return ResponseEntity.ok(books.save(book));
    }

    // DELETE /api/books/7: takes book 7 out. 204 No Content, or 404 Not Found when there is none.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        // TODO 6: when books.existsById(id) is false, give back 404 as in TODO 2. Otherwise call
        // books.deleteById(id), and give back ResponseEntity.noContent().build().
        if (!books.existsById(id)) {
    return ResponseEntity.notFound().build();
}

books.deleteById(id);

return ResponseEntity.noContent().build();
    }
}
