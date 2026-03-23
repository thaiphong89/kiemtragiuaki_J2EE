package kiemtragiuaki.kiemtragiuaki.controller;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import kiemtragiuaki.kiemtragiuaki.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    // Map các đường dẫn cùng về hàm xem trang chủ
    @GetMapping({"/", "/courses", "/home"})
    public String home(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int page, 
            Model model) {
            
        int pageSize = 5; // Yêu cầu: mỗi trang có 5 học phần (0.5đ)
        
        // Gọi Service xử lý Search và Pagination
        List<Course> courses = courseService.getCoursesByPage(keyword, page, pageSize);
        int totalPages = courseService.getTotalPages(keyword, pageSize);

        model.addAttribute("courses", courses);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        
        // Trả biến keyword về lại giao diện để giữ nguyên text trong ô lúc gõ
        model.addAttribute("keyword", keyword);

        return "home";
    }
}
