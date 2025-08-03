public class Main {

    public static void main(String[] args) {

        UserDao userDao = new UserDao();
        OrderDao orderDao = new OrderDao();

        userDao.fetchUser();
        orderDao.fetchOrder();
    }
}

