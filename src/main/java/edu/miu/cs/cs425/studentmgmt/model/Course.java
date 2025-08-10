package edu.miu.cs.cs425.studentmgmt.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "course")
public class Course {
    @Id
    @GeneratedValue
    private Long courseId;
    private String courseCode;
    private String courseName;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "course_student", joinColumns = {
            @JoinColumn(name = "course_id", referencedColumnName = "courseId")
    }, inverseJoinColumns = {
            @JoinColumn(name = "student_id", referencedColumnName = "studentId")
    },
            uniqueConstraints = {
                    @UniqueConstraint(columnNames = {"course_id", "student_id"})
            })
    private List<Student> studentList;

    public Course(Long courseId, String courseCode, String courseName) {
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseName = courseName;
    }
}