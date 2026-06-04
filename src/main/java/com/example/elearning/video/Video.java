package com.example.elearning.video;

import com.example.elearning.comment.Comment;
import com.example.elearning.course.Course;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Video")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private String slug;
    private String title;
    private String thumbnail;
    private String duration;


    private String youtube;
    private Boolean isPublished;

    private Boolean isDeleted;
    @ManyToOne
    private Course course;

    @OneToMany(mappedBy = "video")
    private List<Comment> comments;
}
