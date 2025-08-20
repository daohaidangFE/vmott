package com.dangdh.fresher_management.repository;

import com.dangdh.fresher_management.entity.ProgrammingLanguage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface ProgrammingLanguageRepository extends JpaRepository<ProgrammingLanguage, Integer> {

    // Tìm ngôn ngữ theo tên
    Optional<ProgrammingLanguage> findByName(String name);

    // Tìm một tập hợp các ngôn ngữ dựa trên danh sách ID (rất hữu ích khi thêm ngôn ngữ cho Fresher/Project)
    Set<ProgrammingLanguage> findByIdIn(Set<Integer> ids);
}
