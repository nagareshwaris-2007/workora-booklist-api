// BookRequest.java: what a client sends to add or change a book, as JSON, such as
//
//     {"title": "Godan", "author": "Premchand", "publishedYear": 1936, "genre": "Novel"}
//
// Spring turns that JSON into a BookRequest; a field missing from the JSON is null. There is no id in it: the
// database gives a new book its id, and a PUT request has the id in its address.

package com.example.booklist;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public record BookRequest(String title, String author, Integer publishedYear, String genre) {

    // What is wrong with this request, one message for each problem: an empty list when it can be saved.
    public List<String> problems() {
        List<String> problems = new ArrayList<>();
        // TODO 3: add a message to problems for each rule that this request breaks.
        //   - title, author and genre: call text(problems, "title", title, 200), then the same for author
        //     (at most 120 characters) and genre (at most 60), which adds a message when one is wrong;
        //   - publishedYear: "publishedYear is required" when it is null, and "publishedYear must be from 1
        //     to " followed by this year when it is less than 1 or after this year (Year.now().getValue()).
        // Then give back problems.
        text(problems, "title", title, 200);
text(problems, "author", author, 120);
text(problems, "genre", genre, 60);

int currentYear = Year.now().getValue();

if (publishedYear == null) {
    problems.add("publishedYear is required");
} else if (publishedYear < 1 || publishedYear > currentYear) {
    problems.add("publishedYear must be from 1 to " + currentYear);
}

return problems;
    }

    // Adds a message when value is missing or blank, or longer than max characters. (Done.)
    static void text(List<String> problems, String field, String value, int max) {
        if (value == null || value.isBlank()) {
            problems.add(field + " is required");
        } else if (value.strip().length() > max) {
            problems.add(field + " must be " + max + " characters or fewer");
        }
    }

    // A new Book from this request, without spaces at the ends of its texts. Call it only when problems()
    // is empty. (Done.)
    public Book toBook() {
        return new Book(title.strip(), author.strip(), publishedYear, genre.strip());
    }
}
