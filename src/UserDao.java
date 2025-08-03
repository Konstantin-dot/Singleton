// Класс для работы с пользователями, использует соединение из ConnectionPool
public class UserDao {

    public void fetchUser() {

        ConnectionPool pool = ConnectionPool.get();
        String conn = pool.getConnection();
        System.out.println("[UserDao] Connection ID: " + conn);
        System.out.println("[UserDao] Pool hash: " + System.identityHashCode(pool));
    }
}
