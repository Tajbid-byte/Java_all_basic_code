package firstprogram;
import java.util.ArrayList;
import java.util.List;

class Person {
    protected String name;
    protected String email;

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}
class Member extends Person {
    private String memberId;
    private List<String> borrowedBooks = new ArrayList<>();

    public Member(String name, String email, String memberId) {
        this.name = name;
        this.email = email;
        this.memberId = memberId;
    }

    public void checkoutBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book.getTitle());
            book.setAvailable(false);
            System.out.println("Checked out: " + book.getTitle());
        } else {
            System.out.println("Book is not available.");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book.getTitle())) {
            borrowedBooks.remove(book.getTitle());
            book.setAvailable(true);
            System.out.println("Returned: " + book.getTitle());
        } else {
            System.out.println("This book was not borrowed.");
        }
    }
}

class Librarian extends Person {
    private String employeeId;

    public Librarian(String name, String email, String employeeId) {
        this.name = name;
        this.email = email;
        this.employeeId = employeeId;
    }

    public void addBook(Library library, Book book) {
        library.getBooks().add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBook(Library library, Book book) {
        if (library.getBooks().remove(book)) {
            System.out.println("Book removed: " + book.getTitle());
        } else {
            System.out.println("Book not found in the library.");
        }
    }
}
class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public List<Book> getBooks() {
        return books;
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.name);
    }

    public Book findBook(String isbn) {
        for (Book book : books) {
            if (book.isAvailable() && book.getTitle().equals(isbn)) {
                return book;
            }
        }
        return null;
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("Programming in Java ", "Tajbid", "1352");
        Book book2 = new Book("2024", "Sheikh Hasina", "1847");
        library.getBooks().add(book1);
        library.getBooks().add(book2);

        Member member = new Member("Tajbid", "mitajbid@gmail.com", "M001");
        library.registerMember(member);


        Librarian librarian = new Librarian("Smith", "smith@gmail.com", "S001");

        Book book3 = new Book("To Kill a Sheikh Hasina", "Khaleda zia", "54321");
        librarian.addBook(library, book3);

        member.checkoutBook(book1);
        member.returnBook(book1);
        librarian.removeBook(library, book2);
    }
}
