package com.dangdh.fresher_management.repository;

import com.dangdh.fresher_management.entity.FresherProject;
import com.dangdh.fresher_management.entity.FresherProjectId;
import com.dangdh.fresher_management.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FresherProjectRepository extends JpaRepository<FresherProject, FresherProjectId> {

    // Chức năng: Fresher tìm các dự án mà mình đã tham gia.
    // Lấy ra danh sách các đối tượng Project dựa trên fresherId.
    @Query("SELECT fp.project FROM FresherProject fp WHERE fp.fresher.id = :fresherId")
    List<Project> findProjectsByFresherId(@Param("fresherId") Integer fresherId);
}