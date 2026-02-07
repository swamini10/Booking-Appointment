package Booking.Appointment.Service;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Booking.Appointment.model.Appointment;
import Booking.Appointment.model.Student;
import Booking.Appointment.model.Teacher;
import Booking.Appointment.repository.AppointmentRepository;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment bookAppointment(Student student, Teacher teacher, Appointment appointment) {
        logger.info("Booking appointment for student {} with teacher {}", student.getName(), teacher.getName());
        appointment.setStudent(student);
        appointment.setTeacher(teacher);
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsByStudent(Student student) {
        logger.info("Fetching appointments for student {}", student.getName());
        return appointmentRepository.findByStudent(student);
    }

    public List<Appointment> getAppointmentsByTeacher(Teacher teacher) {
        logger.info("Fetching appointments for teacher {}", teacher.getName());
        return appointmentRepository.findByTeacher(teacher);
    }

    public void approveAppointment(Long appointmentId) {
        logger.info("Approving appointment {}", appointmentId);
        Appointment appointment = appointmentRepository.findById(appointmentId).orElse(null);
        if (appointment != null) {
            appointment.setStatus(Appointment.Status.approved);
            appointmentRepository.save(appointment);
        }
    }

    public void cancelAppointment(Long appointmentId) {
        logger.info("Cancelling appointment {}", appointmentId);
        Appointment appointment = appointmentRepository.findById(appointmentId).orElse(null);
        if (appointment != null) {
            appointment.setStatus(Appointment.Status.cancelled);
            appointmentRepository.save(appointment);
        }
    }
}