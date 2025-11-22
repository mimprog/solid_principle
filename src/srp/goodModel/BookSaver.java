package srp.goodModel;

class BookSaver {
    public void saveToDatabase(Book book) {
        System.out.println("\nSauvegarde de '" + book.getTitle() + "' en base de données...");
    }

    public void saveToFile(Book book, String filename) {
        System.out.println("\nSauvegarde de '" + book.getTitle() + "' dans " + filename);
    }
}

class BookBusinessLogic {
    public void emprunter(Book book, String lecteur) {
        System.out.println("\nEmprunt du livre '" + book.getTitle() + "' par " + lecteur);
    }

    public void autreService(Book book) {
        System.out.println("\nAutre logique métier sur le livre '" + book.getTitle());
    }
}