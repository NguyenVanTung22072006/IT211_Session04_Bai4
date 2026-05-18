package com.example.it211_session04_bai4.controller;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {
        private String productId;
        private String productName;
        private double price;
        private int quantity;
        public Product() {
        }

        public Product(String productId,
                       String productName,
                       double price,
                       int quantity) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductId() {
            return productId;
        }
        public void setProductId(String productId) {
            this.productId = productId;
        }
        public String getProductName() {
            return productName;
        }
        public void setProductName(String productName) {
            this.productName = productName;
        }
        public double getPrice() {
            return price;
        }
        public void setPrice(double price) {
            this.price = price;
        }
        public int getQuantity() {
            return quantity;
        }
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }
    private final List<Product> productList = new ArrayList<>();
    public ProductController() {
        productList.add(new Product(
                "P001",
                "Laptop",
                1500,
                10
        ));
        productList.add(new Product(
                "P002",
                "Mouse",
                25,
                50
        ));
    }

    @PutMapping("/{productId}")
    public Object updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {
        for (Product product : productList) {
            if (product.getProductId()
                    .equalsIgnoreCase(productId)) {
                product.setProductName(
                        updatedProduct.getProductName());
                product.setPrice(
                        updatedProduct.getPrice());
                product.setQuantity(
                        updatedProduct.getQuantity());
                return product;
            }
        }

        return "Không tìm thấy sản phẩm với ID: " + productId;
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(
            @PathVariable String productId) {
        for (Product product : productList) {
            if (product.getProductId()
                    .equalsIgnoreCase(productId)) {
                productList.remove(product);
                return "Xóa sản phẩm thành công: "
                        + productId;
            }
        }
        return "Không tìm thấy sản phẩm với ID: "
                + productId;
    }
}