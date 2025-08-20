package com.dangdh.fresher_management.repository;

import com.dangdh.fresher_management.entity.Center;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CenterRepository extends JpaRepository<Center, Integer> {

    // Tìm trung tâm theo tên để kiểm tra trùng lặp trước khi tạo mới
    Optional<Center> findByName(String name);

    // Kiểm tra sự tồn tại của trung tâm theo tên
    boolean existsByName(String name);
}

