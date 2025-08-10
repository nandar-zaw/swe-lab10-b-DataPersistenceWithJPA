package edu.miu.cs.cs425.studentmgmt.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue
    private Long studentId;

    @Column(nullable = false)
    private String StudentNumber;

    @Column(nullable = false)
    private String firstName;

    private String middleName;

    @Column(nullable = false)
    private String lastName;
    private Double cgpa;
    private LocalDate dateOfEnrollment;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "transcript_id", referencedColumnName = "id")
    private Transcript primaryTranscript;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "classroom_id", referencedColumnName = "classroomId")
    private Classroom classroom;

    @ManyToMany(mappedBy = "studentList", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Course> courses;

    public Student(Long studentId, String studentNumber, String firstName, String middleName, String lastName, Double cgpa, LocalDate dateOfEnrollment) {
        this.studentId = studentId;
        StudentNumber = studentNumber;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.cgpa = cgpa;
        this.dateOfEnrollment = dateOfEnrollment;
    }
}
