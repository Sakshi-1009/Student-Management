package com.bits.sga.school.dto;

/** Result row from INNER JOIN of enrollments → students ↔ courses (JavaBean accessors for JSP EL). */
public class StudentCourseRow {

    private Long studentId;
    private String studentName;
    private String studentEmail;
    private Long courseId;
    private String courseCode;
    private String courseTitle;
    private int credits;
    private String grade;

    public StudentCourseRow(
            Long studentId,
            String studentName,
            String studentEmail,
            Long courseId,
            String courseCode,
            String courseTitle,
            int credits,
            String grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.credits = credits;
        this.grade = grade;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCredits() {
        return credits;
    }

    public String getGrade() {
        return grade;
    }
}
