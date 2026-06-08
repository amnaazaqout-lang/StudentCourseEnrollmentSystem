package Models;

import java.time.LocalDate;

public class Enrollment {

    private final int id;
    private final String studentId;
    private final String courseId;
    private final LocalDate enrollmentDate;

    public Enrollment(int id, String studentId, String courseId, LocalDate enrollmentDate) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
    }

    public int getId() {
        return id;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
}