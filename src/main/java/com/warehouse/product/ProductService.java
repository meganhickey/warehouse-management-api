package com.warehouse.product;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        productRepository.findAll().forEach(products::add);

        return products;
    }

    public Product saveProduct(Product product) {

        if (product.getName() == null ||
                product.getName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Product name is required");
        }

        if (!Double.isFinite(product.getPrice()) ||
                product.getPrice() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price must be a valid non-negative number");
        }

        if (product.getStock() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Stock cannot be negative");
        }

        product.setId(null);

        return productRepository.save(product);
    }

    public List<Product> sortByPrice(List<Product> products) {

        for (int i = 1; i < products.size(); i++) {

            Product current = products.get(i);
            int j = i;

            while (j > 0 &&
                    products.get(j - 1).getPrice() > current.getPrice()) {

                products.set(j, products.get(j - 1));
                j--;
            }

            products.set(j, current);
        }

        return products;
    }

    public List<Product> sortByStock(List<Product> products) {

        for (int i = 1; i < products.size(); i++) {

            Product current = products.get(i);
            int j = i;

            while (j > 0 &&
                    products.get(j - 1).getStock() > current.getStock()) {

                products.set(j, products.get(j - 1));
                j--;
            }

            products.set(j, current);
        }

        return products;
    }

    public List<Product> getSortedProducts(String by) {

        List<Product> products = getAllProducts();

        if ("price".equalsIgnoreCase(by)) {
            return sortByPrice(products);
        } else if ("stock".equalsIgnoreCase(by)) {
            return sortByStock(products);
        } else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sorting option must be price or stock");
        }
    }
}