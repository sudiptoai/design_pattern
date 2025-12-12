package singleton;

import javax.xml.crypto.Data;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class DatabaseImplementation implements ConnectionPool{

    private int maxConnections;
    private BlockingQueue<DatabaseConnection> queue;

    DatabaseImplementation(int maxConnections){
        this.maxConnections = maxConnections;
        queue = new ArrayBlockingQueue<>(maxConnections);
        initializePool();
    }

    private DatabaseConnection createConnection(){
        return new DatabaseConnection();
    }
    @Override
    public void initializePool() {
        for(int i = 0; i < maxConnections; i++){
            queue.add(createConnection());
        }
    }

    @Override
    public DatabaseConnection getConnection() {
        try {
            return queue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void releaseConnection(DatabaseConnection connection) {
        try {
            if(connection != null){
                queue.put(connection);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getAvailableConnectionsCount() {
        return queue.size();
    }

    @Override
    public int getTotalConnectionsCount() {
        return maxConnections;
    }
}
