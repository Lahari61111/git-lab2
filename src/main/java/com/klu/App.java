package com.klu;

import com.klu.dao.ProductDAO;
import com.klu.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // 1. INSERT products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mobile", "Android Phone", 25000, 20);

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        System.out.println("Products inserted successfully");

        // 2. RETRIEVE product
        Product product = dao.getProduct(1);
        if (product != null) {
            System.out.println("Retrieved: " + product.getName() +
                    " Price: " + product.getPrice());
        }

        // 3. UPDATE product
        product.setPrice(70000);
        product.setQuantity(8);
        dao.updateProduct(product);
        System.out.println("Product updated");

        // 4. DELETE product
        dao.deleteProduct(2);
        System.out.println("Product deleted");

        System.out.println("CRUD operations completed");
    }
}




