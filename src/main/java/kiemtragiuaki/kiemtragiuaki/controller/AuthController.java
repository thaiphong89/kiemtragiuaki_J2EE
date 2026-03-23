package kiemtragiuaki.kiemtragiuaki.controller;

import kiemtragiuaki.kiemtragiuaki.model.Student;
import kiemtragiuaki.kiemtragiuaki.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    // Xem form đăng nhập tùy chỉnh
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Trả về giao diện login.html
    }

    // Xem form đăng ký
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        // Khởi tạo một đối tượng Student trống đưa xuống màn hình Form
        model.addAttribute("student", new Student());
        return "register";
    }

    // Xử lý nộp form
    @PostMapping("/register")
    public String registerStudentAccount(@ModelAttribute("student") Student student, Model model) {
        try {
            // Lưu xuống Database
            studentService.registerStudent(student);
            // Báo thành công và tự đưa về trang chủ kem theo param ?success=true
            return "redirect:/?success=true";
        } catch (Exception e) {
            // Catch Exception phòng trường hợp trùng email, username do ràng buộc UNIQUE
            model.addAttribute("error", "Username hoặc Email này đã được đăng ký, vui lòng chọn tên khác!");
            return "register";
        }
    }
}
