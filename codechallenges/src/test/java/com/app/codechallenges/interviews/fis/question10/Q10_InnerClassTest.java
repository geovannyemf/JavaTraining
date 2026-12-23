package com.app.codechallenges.interviews.fis.question10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Q10_InnerClassTest {

    @Test
    void createBookViaLibraryInstance() {
        Q10_InnerClass lib = new Q10_InnerClass("City Library");
        Q10_InnerClass.Book book = lib.new Book("Clean Code");

        assertEquals("Clean Code", book.getTitle());
    }

    @Test
    void bookCanAccessOuterClassField() {
        Q10_InnerClass lib = new Q10_InnerClass("City Library");
        Q10_InnerClass.Book book = lib.new Book("Clean Code");

        assertEquals("City Library", book.getLibraryName());
    }

    @Test
    void createBookInOneLine() {
        // Exact pattern from the exam answer
        Q10_InnerClass.Book b = new Q10_InnerClass("City Library").new Book("Clean Code");

        assertEquals("Clean Code", b.getTitle());
    }
}
