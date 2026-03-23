package kiemtragiuaki.kiemtragiuaki.repository;

import kiemtragiuaki.kiemtragiuaki.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
    
    // Thêm hàm tìm kiếm bằng Email để tránh lỗi trùng lặp khi dùng Google OAuth2
    Optional<Student> findByEmail(String email);
}
