package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Tùy chọn: thêm các method tìm kiếm theo field
    User findByUsername(String username);

    User findByEmail(String email);
}
