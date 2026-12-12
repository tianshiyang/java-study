package org.example.chapter03_oop.section01_basic.lesson11_inner_class;

public class ScoreBookDemo {
    static void main() {
        ScoreBook book = new ScoreBook(75, 90);
        ScoreBook.Cursor first = book.openCursor();
        ScoreBook.Cursor second = book.openCursor();

        System.out.println(first.next());     // 75
        System.out.println(first.next());     // 90
        System.out.println(first.hasNext());  // false

        System.out.println(second.next());    // 75
        System.out.println(second.hasNext()); // true
    }
}
