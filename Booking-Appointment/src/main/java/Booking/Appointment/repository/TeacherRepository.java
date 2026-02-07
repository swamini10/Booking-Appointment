package Booking.Appointment.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Booking.Appointment.model.Teacher;
import Booking.Appointment.model.User;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, User> {
}