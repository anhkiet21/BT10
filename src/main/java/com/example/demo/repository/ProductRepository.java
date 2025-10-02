package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Product;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Tìm product theo tên
    Product findByName(String name);

    // Tìm tất cả product trong một category
    List<Product> findByCategoryId(Long categoryId);

    // Tìm tất cả product có giá nhỏ hơn hoặc bằng một giá trị
    List<Product> findByPriceLessThanEqual(Double price);

    // Tìm tất cả product có giá lớn hơn hoặc bằng một giá trị
    List<Product> findByPriceGreaterThanEqual(Double price);
}
