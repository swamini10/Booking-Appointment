package Booking.Appointment.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @OneToOne
    @JoinColumn(name = "id")
    private User user;

    @Column(nullable = false)
    private String name;

    @Column(name = "student_id", unique = true)
    private String studentId;

    private String major;

    // Constructors
    public Student() {}

    public Student(User user, String name, String studentId, String major) {
        this.user = user;
        this.name = name;
        this.studentId = studentId;
        this.major = major;
    }

    // Getters and Setters
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
}