package week_1;
/*
1. Big O Notation

Big O Notation is used to measure the efficiency of an algorithm by describing how its running time grows as the input size increases.

Examples:

O(1) – Constant time
O(log n) – Logarithmic time
O(n) – Linear time
O(n log n) – Linearithmic time
O(n²) – Quadratic time

It helps compare algorithms independently of hardware and programming language.

2. Best, Average and Worst Case
Linear Search
Best Case: O(1) (element found at first position)
Average Case: O(n)
Worst Case: O(n) (element at last position or not found)
Binary Search
Best Case: O(1) (middle element is the target)
Average Case: O(log n)
Worst Case: O(log n)

Note: Binary Search works only on a sorted array. */

import java.util.*;

class Product {
    int productId;
    String productName;
    String category;

    Product(int productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }

    public String toString() {
        return productId + " " + productName + " " + category;
    }
}

public class data_structures_1 {

    // Linear Search
    public static Product linearSearch(Product[] products, int id) {
        for (Product p : products) {
            if (p.productId == id)
                return p;
        }
        return null;
    }

    // Binary Search
    public static Product binarySearch(Product[] products, int id) {
        int low = 0;
        int high = products.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (products[mid].productId == id)
                return products[mid];

            if (products[mid].productId < id)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return null;
    }

    public static void main(String[] args) {

        Product[] products = {
                new Product(101, "Laptop", "Electronics"),
                new Product(102, "Phone", "Electronics"),
                new Product(103, "Shoes", "Fashion"),
                new Product(104, "Watch", "Accessories"),
                new Product(105, "Bag", "Fashion")
        };

        int searchId = 104;

        Product result1 = linearSearch(products, searchId);

        if (result1 != null)
            System.out.println("Linear Search Found: " + result1);
        else
            System.out.println("Product Not Found");

        Arrays.sort(products, (a, b) -> a.productId - b.productId);

        Product result2 = binarySearch(products, searchId);

        if (result2 != null)
            System.out.println("Binary Search Found: " + result2);
        else
            System.out.println("Product Not Found");
    }
}