package com.dangdh.fresher_management.repository;

import com.dangdh.fresher_management.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {

    // Tìm dự án theo mã code để kiểm tra trùng lặp
    Optional<Project> findByProjectCode(String projectCode);

    // Kiểm tra sự tồn tại của dự án theo mã code
    boolean existsByProjectCode(String projectCode);

}
