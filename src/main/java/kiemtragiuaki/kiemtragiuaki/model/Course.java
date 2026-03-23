package kiemtragiuaki.kiemtragiuaki.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // Tên học phần

    @Column(nullable = false)
    private int credits; // Số tín chỉ

    @Column(name = "lecturer", nullable = false)
    private String instructor; // Giảng viên

    @Column(name = "image")
    private String imageUrl; // Hình ảnh minh họa
}
