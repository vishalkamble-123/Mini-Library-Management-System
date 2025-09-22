package growfinix;

import java.util.*;



public class LibrarySystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) 
        {
            System.out.println("\n1. Add Book\n2. Register Member\n3. Issue Book\n4. Return Book\n5. Show Books\n6. Show Members\n0. Exit");
            int choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter book ID, title, author: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    String title = sc.nextLine();
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    System.out.print("Enter member ID, name: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();
                    String name = sc.nextLine();
                    library.registerMember(new Member(memberId, name));
                    break;

                case 3:
                    System.out.print("Enter book ID and member ID: ");
                    library.issueBook(sc.nextInt(), sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter book ID and member ID: ");
                    library.returnBook(sc.nextInt(), sc.nextInt());
                    break;

                case 5:
                    library.showAllBooks();
                    break;

                case 6:
                    library.showAllMembers();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}
