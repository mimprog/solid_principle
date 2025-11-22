package dip.goodModel;

public class Main {
    public static void main(String[] args) {
        Database database;
        database = new MYSQLDatabse();
        OrderProcessor order = new OrderProcessor(database);
        order.processOrder("Donnees a sauvergarder");

        database = new MongoDBDatabase();
        OrderProcessor order1 = new OrderProcessor(database);
        order1.processOrder("Donnees a sauvergarder");

    }
}
