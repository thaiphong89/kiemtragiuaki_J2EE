package kiemtragiuaki.kiemtragiuaki.service;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import kiemtragiuaki.kiemtragiuaki.model.Enrollment;
import kiemtragiuaki.kiemtragiuaki.model.Student;
import kiemtragiuaki.kiemtragiuaki.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public boolean enroll(Student student, Course course) {
        // Nếu sinh viên đã đăng ký học phần này trước đó -> từ chối
        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            return false;
        }

        // Tạo hóa đơn đăng ký (Enrollment) mới
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDateTime.now());
        
        // Lưu giao dịch lấy chỗ
        enrollmentRepository.save(enrollment);
        return true;
    }

    // Lấy toàn bộ lịch sử đăng ký của sinh viên này
    public java.util.List<Enrollment> getEnrollmentsByStudent(Student student) {
        return enrollmentRepository.findByStudent(student);
    }
}
