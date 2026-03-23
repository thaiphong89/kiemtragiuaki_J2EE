package kiemtragiuaki.kiemtragiuaki.repository;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import kiemtragiuaki.kiemtragiuaki.model.Enrollment;
import kiemtragiuaki.kiemtragiuaki.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    // Hàm kiểm tra sinh viên đó đã đăng ký môn này chưa
    boolean existsByStudentAndCourse(Student student, Course course);
    
    // Hàm lấy toàn bộ danh sách Hóa đơn đăng ký của Sinh viên
    List<Enrollment> findByStudent(Student student);
}
