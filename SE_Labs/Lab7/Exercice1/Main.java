
class Database {
    private static Database instance = null;
    private String name;

    private Database(String name) {
        this.name = name;
    }

    public static Database getInstance(String name) {
        if (instance == null) {
            instance = new Database(name);
        }
        return instance;
    }

    public void getConnection() {
        System.out.println("You are connected to the database " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Database db1 = Database.getInstance("Database1");
        Database db2 = Database.getInstance("Database2");
        db1.getConnection();
        db2.getConnection();
        System.out.println(db1 == db2);
    }
}
