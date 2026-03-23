package kiemtragiuaki.kiemtragiuaki.service;

import kiemtragiuaki.kiemtragiuaki.model.Role;
import kiemtragiuaki.kiemtragiuaki.model.Student;
import kiemtragiuaki.kiemtragiuaki.repository.RoleRepository;
import kiemtragiuaki.kiemtragiuaki.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    public void registerStudent(Student student) {
        // Tìm quyền STUDENT mặc định có trong CSDL (id = 2 theo Database Seed)
        Role defaultRole = roleRepository.findByName("STUDENT").orElse(null);
        
        // Nếu có Role STUDENT, tự động gán vào danh sách quyền của tài khoản mới
        if (defaultRole != null) {
            student.getRoles().add(defaultRole);
        }

        // Thực hiện lệnh lưu xuống database
        // (Nếu dùng Spring Security thực tế, sẽ có thêm đoạn mã hóa mật khẩu ở đây)
        studentRepository.save(student);
    }
}
