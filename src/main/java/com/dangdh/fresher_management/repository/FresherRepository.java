package com.dangdh.fresher_management.repository;

import com.dangdh.fresher_management.dto.StatisticScoreDto;
import com.dangdh.fresher_management.entity.Fresher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FresherRepository extends JpaRepository<Fresher, Integer> {

    // Kiểm tra email và số điện thoại đã tồn tại chưa
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);

    // Tìm Fresher theo email (để lấy thông tin hoặc cho việc đăng nhập)
    Optional<Fresher> findByEmail(String email);

    // Chức năng: Tìm kiếm Fresher theo tên
    List<Fresher> findByFullNameContainingIgnoreCase(String name);

    // Chức năng: Tìm kiếm Fresher theo ngôn ngữ lập trình
    List<Fresher> findByLanguages_NameContainingIgnoreCase(String languageName);

    // Chức năng: Đếm số lượng Fresher theo từng trung tâm (cho Dashboard)
    // Trả về một List các mảng Object, mỗi mảng chứa [tên trung tâm, số lượng fresher]
    @Query(value = "SELECT c.name, COUNT(f.id) " +
            "FROM centers c " +
            "LEFT JOIN freshers f ON c.id = f.center_id " +
            "GROUP BY c.name " +
            "ORDER BY c.name",
            nativeQuery = true)
    List<Object[]> countFreshersByCenter();

    // Chức năng: Thống kê Fresher theo điểm số (cho Dashboard)
    // Sử dụng DTO Projection để kết quả trả về sạch sẽ hơn
    @Query(value = "SELECT " +
            "    CASE " +
            "        WHEN (assignment1_score + assignment2_score + assignment3_score) / 3 < 5 THEN 'Yếu (<5)' " +
            "        WHEN (assignment1_score + assignment2_score + assignment3_score) / 3 < 7 THEN 'Trung bình (5-7)' " +
            "        WHEN (assignment1_score + assignment2_score + assignment3_score) / 3 < 8 THEN 'Khá (7-8)' " +
            "        ELSE 'Giỏi (>=8)' " +
            "    END as score_range, " +
            "    COUNT(id) as fresher_count " +
            "FROM freshers " +
            "WHERE assignment1_score IS NOT NULL AND assignment2_score IS NOT NULL AND assignment3_score IS NOT NULL " +
            "GROUP BY score_range",
            nativeQuery = true)
    List<Object[]> countFreshersByScoreRange();
}