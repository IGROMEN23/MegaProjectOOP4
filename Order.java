import java.util.Arrays;

public class Order {
    private int orderNumber;
    private String ordersFile = "databaseOfOrders.txt";

    public Order() {

    }
    public void processOrder(String[] NameProducts, int[] countOfProduct, int cost) {
        int num = orderNumber++;
        System.out.println(num);
        ordersFile = "Номер замовлення: " + orderNumber;
        System.out.println("Номер замовлення: " + orderNumber);
        System.out.println("Список замовлення: " + Arrays.toString(NameProducts));;
        System.out.println("Ціна за всі товари: " + cost);
        Pay pay = new Pay();
        pay.processPayment();
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getOrdersFile() {
        return ordersFile;
    }

    public void setOrdersFile(String ordersFile) {
        this.ordersFile = ordersFile;
    }
}