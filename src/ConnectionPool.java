import java.util.UUID;

// Singleton-класс, представляющий пул соединений к базе данных
public class ConnectionPool {

    // Приватный конструктор
    private ConnectionPool() {
        System.out.println("ConnectionPool created!");
    }

    // Ленивый Holder для потокобезопасной инициализации
    private static class Holder {
        private static final ConnectionPool INSTANCE = new ConnectionPool();
    }

    // Получение экземпляра пула соединений
    public static ConnectionPool get() {
        return Holder.INSTANCE;
    }

    // Получение соединения (заглушка)
    public String getConnection() {
        return "conn-" + UUID.randomUUID();
    }
}
