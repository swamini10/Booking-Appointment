package Booking.Appointment.model;

import jakarta.persistence.*;

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @OneToOne
    @JoinColumn(name = "id")
    private User user;

    @Column(nullable = false)
    private String name;

    private String department;

    private String subject;

    @Column(columnDefinition = "TEXT")
    private String bio;

    // Constructors
    public Teacher() {}

    public Teacher(User user, String name, String department, String subject, String bio) {
        this.user = user;
        this.name = name;
        this.department = department;
        this.subject = subject;
        this.bio = bio;
    }

    // Getters and Setters
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
}