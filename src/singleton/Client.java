package singleton;

public class Client {
    private final int maxConnections = 10;
    DatabaseImplementation db = new DatabaseImplementation(maxConnections);
    DatabaseImplementation db1 = new DatabaseImplementation(maxConnections);

    public static void main(String[] args) {
        Client client = new Client();
        System.out.println(client.db.getTotalConnectionsCount());
        client.db.getConnection();
        System.out.println(client.db.getAvailableConnectionsCount());
        client.db.getConnection();
        client.db1.getConnection();
        System.out.println(client.db.getAvailableConnectionsCount());
        client.db.releaseConnection(DatabaseConnection.getInstance());
        client.db1.getConnection();
        System.out.println(client.db);
        System.out.println(client.db1);
        client.db.getConnection();
        System.out.println(client.db.getAvailableConnectionsCount());
    }
}
