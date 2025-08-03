// Класс для работы с заказами, использует соединение из ConnectionPool
public class OrderDao {

    public void fetchOrder() {

        ConnectionPool pool = ConnectionPool.get();
        String conn = pool.getConnection();
        System.out.println("[OrderDao] Connection ID: " + conn);
        System.out.println("[OrderDao] Pool hash: " + System.identityHashCode(pool));
    }
}
