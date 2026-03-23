-- Tạo Database (Giả sử tên là course_registration)
CREATE DATABASE IF NOT EXISTS course_registration;
USE course_registration;

-- 1. Bảng Category (Danh mục học phần)
CREATE TABLE category (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- 2. Bảng Role (Quyền)
CREATE TABLE role (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- 3. Bảng Student (Người dùng hệ thống: cả Admin và Sinh viên)
CREATE TABLE student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

-- 4. Bảng phân quyền student_role (Nhiều-Nhiều)
CREATE TABLE student_role (
    student_id INT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (student_id, role_id),
    CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES role(role_id) ON DELETE CASCADE
);

-- 5. Bảng course (Khóa học/Học phần)
CREATE TABLE course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    image VARCHAR(255),
    credits INT NOT NULL,
    lecturer VARCHAR(255) NOT NULL,
    category_id INT,
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES category(id) ON DELETE SET NULL
);

-- 6. Bảng Enrollment (Đăng ký học phần)
CREATE TABLE enrollment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enroll_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_enroll_student FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_enroll_course FOREIGN KEY (course_id) REFERENCES course(id) ON DELETE CASCADE
);

-- =========================================================
-- DỮ LIỆU MẪU (SEED DATA)
-- =========================================================

-- Thêm quyền (Roles)
INSERT INTO role (name) VALUES ('ADMIN'), ('STUDENT');

-- Thêm Danh mục (Category)
INSERT INTO category (name) VALUES ('Khoa học máy tính'), ('Toán học'), ('Cơ sở dữ liệu'), ('Kỹ năng mềm');

-- Thêm Users mẫu (Mật khẩu nên được mã hóa BCrypt khi áp dụng vào Code Spring Boot)
INSERT INTO student (username, password, email) VALUES 
('admin1', '123456', 'admin1@school.edu.vn'),
('sinhvien1', '123456', 'sv1@student.edu.vn');

-- Cấp quyền (Admin và Student)
INSERT INTO student_role (student_id, role_id) VALUES 
(1, 1), -- admin1 mang quyền ADMIN (role_id = 1)
(2, 2); -- sinhvien1 mang quyền STUDENT (role_id = 2)

-- Thêm Khóa học mẫu
INSERT INTO course (name, image, credits, lecturer, category_id) VALUES 
('Lập trình Spring Boot', 'spring.png', 4, 'Nguyễn Văn A', 1),
('Toán rời rạc', 'toan.png', 3, 'Trần Thị B', 2),
('Hệ quản trị CSDL MySQL', 'mysql.png', 3, 'Lê Văn C', 3);

-- Đăng ký học phần mẫu 
INSERT INTO enrollment (student_id, course_id) VALUES 
(2, 1), -- sv1 đăng ký Spring Boot
(2, 3); -- sv1 đăng ký MySQL
