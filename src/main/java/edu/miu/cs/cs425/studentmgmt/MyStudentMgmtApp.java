package edu.miu.cs.cs425.studentmgmt;

import edu.miu.cs.cs425.studentmgmt.model.Classroom;
import edu.miu.cs.cs425.studentmgmt.model.Course;
import edu.miu.cs.cs425.studentmgmt.model.Student;
import edu.miu.cs.cs425.studentmgmt.model.Transcript;
import edu.miu.cs.cs425.studentmgmt.service.ClassroomService;
import edu.miu.cs.cs425.studentmgmt.service.CourseService;
import edu.miu.cs.cs425.studentmgmt.service.StudentService;
import edu.miu.cs.cs425.studentmgmt.service.TranscriptService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class MyStudentMgmtApp implements CommandLineRunner {
    private final StudentService studentService;
    private final CourseService courseService;
    private final TranscriptService transcriptService;
    private final ClassroomService classroomService;

    public MyStudentMgmtApp(StudentService studentService, CourseService courseService, TranscriptService transcriptService, ClassroomService classroomService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.transcriptService = transcriptService;
        this.classroomService = classroomService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyStudentMgmtApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        var transcript = new Transcript(
                null,
                "BS Computer Science New "
        );
        var classroom = new Classroom(
                null,
                "MCLaughlin Building New ",
                "M106"
        );
        var course =
                new Course(
                null,
                "CS401",
                "Modern Programming Practices New "
        );
        var course_01 =
                new Course(
                        null,
                        "CS405",
                        "Software Engineering"
                );
        var student = new Student(
                null,
                "000-61-0001",
                "Hnin",
                "Zaw",
                "Smith",
                3.45,
                LocalDate.of(2019, 5, 24)
        );
        var student_01 = new Student(
                null,
                "000-61-0901",
                "Thae",
                "Lay",
                "Zaw",
                3.45,
                LocalDate.of(2019, 5, 24)
        );
        //save data first
        studentService.saveStudent(student);
        studentService.saveStudent(student_01);
        courseService.saveCourse(course);
        courseService.saveCourse(course_01);
        classroomService.saveClassroom(classroom);
        transcriptService.saveTranscript(transcript);

        //set data for one to one of student and transcript
        transcript.setStudent(student);
        student.setPrimaryTranscript(transcript);

        //set data for one to many of student and classroom( 1-many from student-classroom and many-1 from classroom to student)
        student.setClassroom(classroom);
        classroom.setStudents(List.of(student, student_01));

        //set data for many to many of students and courses
        student_01.setCourses(List.of(course,course_01));
        course_01.setStudentList(List.of(student,student_01));

        //save student
        studentService.saveStudent(student);
        studentService.saveStudent(student_01);

        //save courses
//        courseService.saveCourse(course);
        courseService.saveCourse(course_01);

        //save classroom
//        classroomService.saveClassroom(classroom);
//
//        //save transcript
//        transcriptService.saveTranscript(transcript);

    }
}
