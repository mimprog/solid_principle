package srp.badModel;

public class Main {

    public static void main(String[] args) {

        Book book = new Book("Les principes SOLID", "Etudiants de M1-GL", "Revision de principes SOLID");
        book.printToScreen();
        book.saveToDatabase();
        book.emprunter("Marcial");
    }
}