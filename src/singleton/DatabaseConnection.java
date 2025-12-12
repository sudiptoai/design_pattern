package singleton;

import java.util.concurrent.locks.ReentrantLock;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private static final ReentrantLock lock = new ReentrantLock();

    DatabaseConnection() {
    }
    public static DatabaseConnection getInstance() {
        try{
            lock.lock();
            if (instance == null) {
                instance = new DatabaseConnection();
            }
        }finally {
            lock.unlock();
        }
        return instance;
    }
}
