package dip.goodModel;

public class MYSQLDatabse implements Database {

    @Override
    public void save(String data) {
        System.out.println("Saving to mysql: " + data);
    }
}
