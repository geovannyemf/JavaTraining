package com.app.codechallenges.interviews.fis.question10;

public class Q10_InnerClass {

    public class Book {
        private String title;

        public Book(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }

        public String getLibraryName() {
            return Q10_InnerClass.this.name;
        }
    }

    private String name;

    public Q10_InnerClass(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // To instantiate Book, you need a Library instance first:
    // Q10_InnerClass lib = new Q10_InnerClass("City Library");
    // Q10_InnerClass.Book book = lib.new Book("Clean Code");
    //
    // Or in one line (as the exam shows):
    // Q10_InnerClass.Book b = new Q10_InnerClass("City Library").new Book("Clean Code");
}
