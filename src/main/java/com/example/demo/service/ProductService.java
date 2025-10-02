package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Lấy tất cả product
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Lấy product theo id
    public Product getProductById(Long id) {
        Optional<Product> optional = productRepository.findById(id);
        return optional.orElse(null);
    }

    // Tạo hoặc cập nhật product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Xóa product theo id
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Lấy sản phẩm theo category
    public List<Product> getProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
}
