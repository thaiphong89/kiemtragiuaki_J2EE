package kiemtragiuaki.kiemtragiuaki.repository;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    // Tìm kiếm khóa học theo tên có chứa từ khóa (Không phân biệt hoa thường)
    Page<Course> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    // Đếm tổng số lượng trả về phục vụ phân trang
    long countByNameContainingIgnoreCase(String name);
}
