package kiemtragiuaki.kiemtragiuaki.controller;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import kiemtragiuaki.kiemtragiuaki.model.Student;
import kiemtragiuaki.kiemtragiuaki.repository.StudentRepository;
import kiemtragiuaki.kiemtragiuaki.service.CourseService;
import kiemtragiuaki.kiemtragiuaki.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/enroll")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/{courseId}")
    public String enrollCourse(@PathVariable Long courseId, Authentication authentication, RedirectAttributes redirectAttributes) {
        
        // Trích xuất Tên Sinh viên đang Login từ Session của Spring Security
        String username = authentication.getName();
        Student student = studentRepository.findByUsername(username).orElse(null);
        Course course = courseService.getCourseById(courseId);

        if (student != null && course != null) {
            // Xử lý Gọi Service thực hiện đăng ký 
            boolean success = enrollmentService.enroll(student, course);
            if (success) {
                // Flash Attribute giúp ném thông báo thành công ra URL chuyển hướng
                redirectAttributes.addFlashAttribute("enrollSuccess", "🥳 Ghi danh thành công học phần: " + course.getName());
            } else {
                redirectAttributes.addFlashAttribute("enrollError", "⚠️ Cảnh báo! Bạn đã đăng ký học phần '" + course.getName() + "' trước đó rồi, không thể ghi danh đúp!");
            }
        }
        
        // Quay trở lại cập nhật trạng thái tại trang chủ
        return "redirect:/home";
    }

    // Hiển thị danh sách khóa học Sinh viên ĐÃ ĐĂNG KÝ
    @GetMapping("/my-courses")
    public String viewMyCourses(Authentication authentication, org.springframework.ui.Model model) {
        String username = authentication.getName();
        Student student = studentRepository.findByUsername(username).orElse(null);

        if (student != null) {
            // Truyền danh sách hóa đơn chứa thông tin môn học xuống View
            model.addAttribute("enrollments", enrollmentService.getEnrollmentsByStudent(student));
        }

        // Tên template chứa giảo diện My Courses
        return "my-courses";
    }
}
