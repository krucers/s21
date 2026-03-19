import java.util.Arrays;
import java.util.Objects;
public class Main {
    public static void main(String[] args) {
        // Создаем товары
        Product p1 = new Product(101, "Ноутбук", 50000, "Электроника");
        Product p2 = new Product(102, "Мышь", 1500, "Аксессуары");
        Product p3 = new Product(101, "Другое название", 99999, "Электроника"); // тот же id и категория, что у p1
        Product p4 = new Product(103, "Клавиатура", 3000, "Аксессуары");
        Product p5 = new Product(104, "Монитор", 20000, "Электроника");

        System.out.println("=== Товары ===");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);

        System.out.println("\n=== Сравнение товаров ===");
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1.equals(p3): " + p1.equals(p3));
        System.out.println("p2.equals(p4): " + p2.equals(p4));

        // Создаем заказы
        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p2};
        Product[] basket3 = {p2, p1};
        Product[] basket4 = {p1, p4};
        Product[] basket5 = {p5};

        Order order1 = new Order("Иванов Иван", basket1);
        Order order2 = new Order("Иванов Иван", basket2);
        Order order3 = new Order("Петров Петр", basket1);
        Order order4 = new Order("Иванов Иван", basket3);
        Order order5 = new Order("Иванов Иван", basket4);
        Order order6 = new Order("Иванов Иван", basket5);

        System.out.println("\n=== Заказы ===");
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println(order5);
        System.out.println(order6);

        System.out.println("\n=== Сравнение заказов ===");
        System.out.println("order1.equals(order2): " + order1.equals(order2));
        System.out.println("order1.equals(order3): " + order1.equals(order3));
        System.out.println("order1.equals(order4): " + order1.equals(order4));
        System.out.println("order1.equals(order5): " + order1.equals(order5));
        System.out.println("order1.equals(order6): " + order1.equals(order6));
    }
}
class Product {
    private int id;
    private String name;
    private int price;
    private String category;

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Товар[артикул=" + id + ", название=" + name + ", цена=" + price + ", категория=" + category + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return id == product.id && Objects.equals(category, product.category);
    }

    // Геттеры (опционально)
    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getCategory() { return category; }
}

// Класс заказа
class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Заказ[клиент=" + customer + ", товары=" + Arrays.toString(basket) + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        // Сравниваем клиента
        if (!Objects.equals(customer, order.customer)) return false;
        // Сравниваем корзины (массивы)
        Product[] thisBasket = this.basket;
        Product[] otherBasket = order.basket;
        if (thisBasket == null && otherBasket == null) return true;
        if (thisBasket == null || otherBasket == null) return false;
        if (thisBasket.length != otherBasket.length) return false;
        for (int i = 0; i < thisBasket.length; i++) {
            Product p1 = thisBasket[i];
            Product p2 = otherBasket[i];
            if (p1 == null && p2 == null) continue;
            if (p1 == null || p2 == null) return false;
            if (!p1.equals(p2)) return false;
        }
        return true;
    }
}
