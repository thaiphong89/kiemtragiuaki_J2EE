package kiemtragiuaki.kiemtragiuaki.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @org.springframework.beans.factory.annotation.Autowired
    private OAuth2LoginSuccessHandler oAuth2LoginSuccessHandler;

    // CHÚ Ý: Đề thi thường yêu cầu Hash thay vì lưu chữ thô.
    // Việc sử dụng NoOp (không mã hóa) ở đây nhằm mục đích để dữ liệu Seed (123456)
    // trên CSDL vẫn chạy được ngay khi bạn thử đăng nhập.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Cấu hình các đường dẫn (Theo đề bài đưa ra)
                .requestMatchers("/admin/**").hasRole("ADMIN")       // Chỉ ADMIN truy cập
                .requestMatchers("/enroll/**", "/my-courses").hasRole("STUDENT")    // Chỉ STUDENT 
                .requestMatchers("/", "/courses", "/register", "/login", "/css/**").permitAll() // Xem course và Đăng ký thả tự do
                .anyRequest().authenticated() // Cần đăng nhập cho các trang khác
            )
            .formLogin(form -> form
                .loginPage("/login") // Lấy từ file login.html
                .defaultSuccessUrl("/home", true) // Đăng nhập xong chuyển tới:/home như đề bài
                .failureUrl("/login?error=true") // Trả về thông báo lỗi nếu nhập sai User/Pass
                .permitAll()
            )
            // CẦU NỐI ĐĂNG NHẬP GOOGLE OAUTH2 PURE SPRING
            .oauth2Login(oauth2 -> oauth2
                .loginPage("/login") // Gán form đăng nhập chung có sẵn
                .successHandler(oAuth2LoginSuccessHandler) // Gọi sự kiện đón tài khoản lấy từ Google đẩy vào Database
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            );

        return http.build();
    }
}
