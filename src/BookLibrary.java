class Book{
    String title;
    String author;
    double price;
    boolean isBestSeller;

    // default constructor
    Book(){
        System.out.println("Default Constructor");
    }

    // parameterized constructor
    Book(String title, String author, double price, boolean isBestSeller){
        this.title = title;
        this.author = author;
        this.price = price;
        this.isBestSeller = isBestSeller;

    }

}

public class BookLibrary {
    static void main() {
        Book dune = new Book("Dune","Frank Herbert",599, true);

        System.out.println(dune); // returns memory location inside heap (Book@16b98e56)
        System.out.println(dune.title);
        System.out.println(dune.author);

        Book alchemist = new Book("Alchemist","Paulo Coelho",399, true);

        System.out.println(alchemist.title);
        System.out.println(alchemist.author);
        System.out.println(alchemist.price);
        System.out.println(alchemist.isBestSeller);

    }
}
