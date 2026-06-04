package com.example.elearning.course;

import com.example.elearning.category.Category;
import com.example.elearning.enrollment.Enrollment;
import com.example.elearning.instructor.InstructorProfile;
import com.example.elearning.video.Video;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Course")


public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String slug;
    private String keyword;
    private String title;
    private String description;
    private String thumbnail;
    private Float starRating;
    private Integer countRating;
    private Float totalHours;
    private String level;
    private BigDecimal price;
    private Float discountPercent;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;


    @ManyToOne
    private Category category ;


    @OneToMany(mappedBy = "course")
    private List<Video> videos;

    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;

    @ManyToOne
    @JoinColumn(name = "instruction_id")
    private InstructorProfile instructorProfile;

    private Boolean isPublished;
    private Boolean isDeleted;

}
