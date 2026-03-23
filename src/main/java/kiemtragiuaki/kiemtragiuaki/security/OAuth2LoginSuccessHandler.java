package kiemtragiuaki.kiemtragiuaki.security;

import kiemtragiuaki.kiemtragiuaki.model.Role;
import kiemtragiuaki.kiemtragiuaki.model.Student;
import kiemtragiuaki.kiemtragiuaki.repository.RoleRepository;
import kiemtragiuaki.kiemtragiuaki.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        // Lấy thông tin tài khoản Google trả về
        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();

        // Lấy trường email do Google cung cấp (Bắt buộc phải có)
        String email = oauth2User.getAttribute("email");

        // Sử dụng findByEmail thay vì findByUsername để phát hiện đúng tài khoản gốc!
        // Tránh lỗi MySQL DataIntegrityViolationException: Duplicate entry
        Student student = studentRepository.findByEmail(email).orElse(null);

        if (student == null) {
            // Nếu chưa tồn tại Email này -> Tự động đăng ký nhanh Sinh viên mới bằng Email Google
            student = new Student();
            student.setUsername(email); // Lấy thẳng email làm Tên đăng nhập gốc
            student.setEmail(email);
            // Thiết lập Mật khẩu ảo đặc biệt đánh dấu là dùng Google (không cho đăng nhập thường)
            student.setPassword("[GOOGLE_OAUTH2_ACCOUNT]"); 
            
            // Tự động cấp quyền STUDENT như cơ chế đăng ký truyền thống
            Role defaultRole = roleRepository.findByName("STUDENT").orElse(null);
            if (defaultRole != null) {
                student.getRoles().add(defaultRole);
            }
            // Lưu chốt vào Database
            studentRepository.save(student);
        }

        // --- ĐOẠN QUAN TRỌNG NHẤT --- 
        // Đóng gói sinh viên vừa tìm thấy (hoặc vừa tạo) thông qua CustomUserDetails
        CustomUserDetails customUserDetails = new CustomUserDetails(student);
        
        // Thay thế Token xác thực gốc của Google bằng Token nội bộ của hệ thống
        // Nhờ thao tác này, các hàm như Authentication.getName() ở các Controller khác sẽ lấy tên chính xác
        Authentication newAuth = new UsernamePasswordAuthenticationToken(customUserDetails, null, customUserDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(newAuth);

        // Đăng nhập thành công -> Điều hướng về màn hình /home
        response.sendRedirect("/home");
    }
}
