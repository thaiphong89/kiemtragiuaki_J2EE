package kiemtragiuaki.kiemtragiuaki.service;

import kiemtragiuaki.kiemtragiuaki.model.Course;
import kiemtragiuaki.kiemtragiuaki.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Lấy khóa học theo trang (Hỗ trợ Search)
    public List<Course> getCoursesByPage(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<Course> coursePage;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            coursePage = courseRepository.findByNameContainingIgnoreCase(keyword.trim(), pageable);
        } else {
            coursePage = courseRepository.findAll(pageable);
        }
        return coursePage.getContent();
    }

    // Tính tổng số trang hỗ trợ Search
    public int getTotalPages(String keyword, int size) {
        long totalRecords;
        if (keyword != null && !keyword.trim().isEmpty()) {
            totalRecords = courseRepository.countByNameContainingIgnoreCase(keyword.trim());
        } else {
            totalRecords = courseRepository.count();
        }
        return (int) Math.ceil((double) totalRecords / size);
    }

    // --- CRUD CHO ADMIN ---
    
    // Lấy toàn bộ danh sách
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Lấy chi tiết khóa học theo ID
    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    // Lưu khóa học (Create hoặc Update)
    public void saveCourse(Course course) {
        courseRepository.save(course);
    }

    // Xóa khóa học
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
