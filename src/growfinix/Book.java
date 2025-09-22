package growfinix;

import java.util.ArrayList;
import java.util.HashMap;

class Book 
{
    int id;
    String title, author;
    boolean isAvailable;

    Book(int id, String title, String author) 
    {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    @Override
    public String toString() 
    {
        return id + " - " + title + " by " + author + " | " +
                (isAvailable ? "Available" : "Issued");
    }
}

class Member 
{
    int memberId;
    String name;
    ArrayList<Book> issuedBooks = new ArrayList<>();

    Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    @Override
    public String toString() 
    {
        return memberId + " - " + name + " | Books issued: " + issuedBooks.size();
    }
}

class Library 
{
    ArrayList<Book> books = new ArrayList<>();
    HashMap<Integer, Member> members = new HashMap<>();

    void addBook(Book book) 
    {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    void registerMember(Member member) 
    {
        members.put(member.memberId, member);
        System.out.println("Member registered: " + member);
    }

    void issueBook(int bookId, int memberId) 
    {
        Book book = books.stream().filter(b -> b.id == bookId).findFirst().orElse(null);
        Member member = members.get(memberId);

        if (book == null || member == null) 
        {
            System.out.println("Invalid book/member ID!");
            return;
        }

        if (!book.isAvailable) 
        {
            System.out.println("Book already issued!");
            return;
        }

        if (member.issuedBooks.size() >= 3) 
        {
            System.out.println("Issue limit reached!");
            return;
        }

        member.issuedBooks.add(book);
        book.isAvailable = false;
        System.out.println("Book issued: " + book.title + " to " + member.name);
    }

    void returnBook(int bookId, int memberId) 
    {
        Member member = members.get(memberId);
        if (member == null) return;

        Book book = member.issuedBooks.stream().filter(b -> b.id == bookId).findFirst().orElse(null);

        if (book != null) 
        {
            member.issuedBooks.remove(book);
            book.isAvailable = true;
            System.out.println("Book returned: " + book.title);
        } else 
        {
            System.out.println("This member does not have the book.");
        }
    }

    void showAllBooks() 
    {
        books.forEach(System.out::println);
    }

    void showAllMembers() 
    {
        members.values().forEach(System.out::println);
    }
}