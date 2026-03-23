package kiemtragiuaki.kiemtragiuaki.controller;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import kiemtragiuaki.kiemtragiuaki.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {

    @Autowired
    private CourseService courseService;

    // Xem danh sách toàn bộ học phần (Read - Admin point of view)
    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "admin/course-list";
    }

    // Hiển thị form tạo mới (Create)
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        return "admin/course-form";
    }

    // Xử lý lưu dữ liệu (Create & Update)
    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course) {
        courseService.saveCourse(course);
        return "redirect:/admin/courses";
    }

    // Hiển thị form cập nhật (Update) 
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course != null) {
            model.addAttribute("course", course);
            return "admin/course-form";
        }
        return "redirect:/admin/courses";
    }

    // Xóa khóa học (Delete)
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses";
    }
}
