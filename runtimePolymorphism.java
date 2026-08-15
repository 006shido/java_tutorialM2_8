package module2;


class Book1
{
    String title;
    String author;

    void display()
    {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

class Technical extends Book1
{
    String subject;

    void display()
    {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Subject: " + subject);
    }
}

class Story extends Technical
{
    String genre;

    void display()
    {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Subject: " + subject);
        System.out.println("Genre: " + genre);
    }
}

public class runtimePolymorphism
{
    public static void main(String[] args)
    {
        // Book object
        Book1 b1 = new Book1();
        b1.title = "Java Basics";
        b1.author = "James";
        
        // Technical object
        Technical t1 = new Technical();
        t1.title = "C Programming";
        t1.author = "Dennis";
        t1.subject = "Programming";

        // Story object
        Story s1 = new Story();
        s1.title = "Harry Potter";
        s1.author = "J.K. Rowling";
        s1.subject = "Literature";
        s1.genre = "Fantasy";


        // Book reference
        Book1 b;

        System.out.println("----- BOOK -----");

        b = b1;
        b.display();

        System.out.println("\n----- TECHNICAL BOOK -----");

        b = t1;
        b.display();

        System.out.println("\n----- STORY BOOK -----");

        b = s1;
        b.display();
    }
}
