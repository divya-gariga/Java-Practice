package Inheritance;

public class Book {
    String ISBN;

    public Book(String number) {
        ISBN=number;
    }

    public String getISBN() {
        return ISBN;
    }
    public boolean equals(Object obj) {
        if (obj instanceof Book) {
            Book other = (Book) obj;
            return ISBN.equals(other.getISBN());
        }
        return false;
    }

    public static void main(String[] args) {
        // Swing Tutorial, 2nd editSystem.outn
        Book firstBook  = new Book("0201914670");
        Book secondBook = new Book("0201914670");
        if (firstBook.equals(secondBook)) {
            System.out.println("objects are equal");
        } else {
            System.out.println("objects are not equal");
        }

    }
}
