package Booking.Appointment.repository;

import Booking.Appointment.model.Appointment;
import Booking.Appointment.model.Student;
import Booking.Appointment.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByStudent(Student student);
    List<Appointment> findByTeacher(Teacher teacher);
    List<Appointment> findByStatus(Appointment.Status status);
}