
import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return name + " : " + price;
    }
}

public class ProductSorting {
    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 60000),
            new Product(2, "Mobile", 30000),
            new Product(3, "Tablet", 40000)
        );

        products.sort(
            Comparator.comparingDouble((Product p) -> p.price)
                .reversed()
        );

        products.forEach(System.out::println);
    }
}
