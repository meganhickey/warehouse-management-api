package com.warehouse.product;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductServiceTest {

    @Test
    void testInsertionSort() {

        ProductService service = new ProductService(null);

        List<Product> products = new ArrayList<>();

        products.add(new Product("Keyboard", 49.99, 25));
        products.add(new Product("Monitor", 249.99, 10));
        products.add(new Product("Mouse", 19.99, 50));
        products.add(new Product("Headphones", 79.99, 15));

        List<Double> prices = service.sortByPrice(products)
                .stream()
                .map(Product::getPrice)
                .toList();

        assertEquals(
                List.of(19.99, 49.99, 79.99, 249.99),
                prices
        );

        List<Integer> stocks = service.sortByStock(products)
                .stream()
                .map(Product::getStock)
                .toList();

        assertEquals(
                List.of(10, 15, 25, 50),
                stocks
        );
    }
}