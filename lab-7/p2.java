import java.util.Scanner;

class Book {
    private String authorName;

    public Book(String authorName) {
        this.authorName = authorName;
    }

    public void display() {
        System.out.println("Author Name: " + authorName);
    }
}

class BookPublication extends Book {
    private String title;

    public BookPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    public void display() {
        super.display();
        System.out.println("Title: " + title);
    }
}

class PaperPublication extends Book {
    private String title;

    public PaperPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    public void display() {
        super.display();
        System.out.println("Title: " + title);
    }
}

public class p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 'b' for book and 'p' for paper");
        String choice = sc.nextLine();

        if (choice.equals("b")) {
            System.out.println("Enter author name: ");
            String author = sc.nextLine();
            System.out.println("Enter book title: ");
            String title = sc.nextLine();
            BookPublication bp = new BookPublication(author, title);
            bp.display();
        } else if (choice.equals("p")) {
            System.out.println("Enter author name: ");
            String author = sc.nextLine();
            System.out.println("Enter paper title: ");
            String title = sc.nextLine();
            PaperPublication pp = new PaperPublication(author, title);
            pp.display();
        }
        sc.close();
    }
}