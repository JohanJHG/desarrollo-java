public class Book {
    // Atributos
    private String title;
    private String author;
    private int publicationYear;
    private String genre;

    // Constructor
    public Book(String title, String author, int publicationYear, String genre) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.genre = genre;
        // Aqui se le da valor a los atributos
    }
    public Book(){}
    // Metodos
    
    // Si se pone un metodo de tipo string, se espera a que se le retorne algo, pero si no queremos devolver nada, podemos usar void
    public void readBook(){
        System.out.println("Reading " + title + " by " + author + "\n");
    }

    public void displayInfo(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publication Year: " + publicationYear);
        System.out.println("Genre: " + genre + "\n");
    }
}
