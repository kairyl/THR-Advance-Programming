import java.util.*;

public class Question5 {
    static Stack<Book> library = new Stack<>();

    public static void main(String[] args) {
        // pre-load 5 buku
        library.push(new Book("Why Black Moves First", "Wesley So", 2025));
        library.push(new GeneralBook("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
        library.push(new ChildrenBook("Got Science?", "Rachel Dawes", 2015, 5, true));
        library.push(new GeneralBook("Dune", "Frank Herbert", 1965, "Science Fiction"));
        library.push(new ChildrenBook("The Little Prince", "Antoine de Saint-Exupery", 1943, 5, true));

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. View all books");
            System.out.println("2. Add a book");
            System.out.println("3. Delete a book");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    viewBooks();
                    break;
                case "2":
                    addBook(sc);
                    break;
                case "3":
                    deleteBook(sc);
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }

    static void viewBooks() {
        if (library.isEmpty()) {
            System.out.println("No books in library!");
            return;
        }
        for (Book book : library) {
            book.getInfo();
            System.out.println();
        }
    }

    static void addBook(Scanner sc) {
        System.out.println("Type: 1=Book, 2=GeneralBook, 3=ChildrenBook");
        String type = sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Year of Publication: ");
        int year = Integer.parseInt(sc.nextLine());

        switch (type) {
            case "1":
                library.push(new Book(title, author, year));
                break;
            case "2":
                System.out.print("Genre: ");
                String genre = sc.nextLine();
                library.push(new GeneralBook(title, author, year, genre));
                break;
            case "3":
                System.out.print("Minimum Age: ");
                int minAge = Integer.parseInt(sc.nextLine());
                System.out.print("Has Visualisation (true/false): ");
                boolean hasVis = Boolean.parseBoolean(sc.nextLine());
                library.push(new ChildrenBook(title, author, year, minAge, hasVis));
                break;
            default:
                System.out.println("Invalid type!");
        }
        System.out.println("Book added!");
    }

    static void deleteBook(Scanner sc) {
        System.out.print("Enter title to delete: ");
        String title = sc.nextLine();

        Stack<Book> temp = new Stack<>();
        boolean found = false;

        while (!library.isEmpty()) {
            Book book = library.pop();
            if (book.title.equals(title) && !found) {
                found = true;
            } else {
                temp.push(book);
            }
        }

        while (!temp.isEmpty()) {
            library.push(temp.pop());
        }

        if (found) {
            System.out.println("Book deleted!");
        } else {
            System.out.println("Book not found!");
        }
    }
}