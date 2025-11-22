package dip.badModel;

public class OrderProcessor {

    private MYSQLDatabase database;

    public OrderProcessor() {
        this.database = new MYSQLDatabase();
    }

    public void processOrder(String order) {
        database.save(order);
    }
}
