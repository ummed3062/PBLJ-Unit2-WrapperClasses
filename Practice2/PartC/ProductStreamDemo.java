package Practice2.PartC;

import java.util.*;
import java.util.stream.*;
import java.util.Comparator;



public class ProductStreamDemo {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 80000, "Electronics"),
                new Product("Phone", 50000, "Electronics"),
                new Product("Shirt", 1500, "Clothing"),
                new Product("Jeans", 2000, "Clothing"),
                new Product("Mixer", 3000, "Appliances"),
                new Product("Fridge", 25000, "Appliances")
        );

        // 1. Grouping by Category
        System.out.println("Products grouped by category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, prodList) -> {
            System.out.println(cat + ": " + prodList.stream().map(p -> p.name).collect(Collectors.joining(", ")));
        });

        // 2. Most Expensive Product in Each Category
        System.out.println("\nMost expensive product in each category:");
        Map<String, Optional<Product>> maxProduct = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxProduct.forEach((cat, prod) -> System.out.println(cat + ": " + prod.get().name + " (" + prod.get().price + ")"));

        // 3. Average Price of All Products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage price of all products: " + avgPrice);
    }
}


class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}
