package com.github.demo.service;

import java.util.ArrayList;
import java.util.List;

import com.github.demo.model.Book;

public class BookUtils {

    public static List<Book> getSampleBooks() {
        List<Book> books = new ArrayList<Book>(6);

        books.add(new Book("Jeff Sutherland","Scrum: The Art of Doing Twice the Work in Half the Time", "scrum.jpg"));
        books.add(new Book("Eric Ries","The Lean Startup: How Constant Innovation Creates Radically Successful Businesses", "lean.jpg"));
        books.add(new Book("Geoffrey A. Moore","Crossing the Chasm", "chasm.jpg"));
        books.add(new Book("David Thomas","The Pragmatic Programmer: From Journeyman to Master", "pragmatic.jpg"));
        books.add(new Book("Frederick P. Brooks Jr.", "The Mythical Man-Month: Essays on Software Engineering", "month.jpg"));
        books.add(new Book("Steve Krug","Don't Make Me Think, Revisited: A Common Sense Approach to Web Usability", "think.jpg"));

        return books;
    }

    // public static Book getBkByAuthr(String authr)
    // {
    //     List<Book> books = getSampleBooks();
    //     for(Book bk : books)
    //     {
    //         if(bk.getAuthr().equals(authr))
    //         {
    //             return bk;
    //         }
    //     }
    //     return null;
    // }

    // generate a string citation of the book, for reference.
    // for example, if the book name is "Art of Scrum", published in 2010, and the authors are John Doe, Kartik Gupa, Stuart Myers
    // it should return "Art of Scrum (2010), J. Doe, K. Gupa, S. Myers"
}
