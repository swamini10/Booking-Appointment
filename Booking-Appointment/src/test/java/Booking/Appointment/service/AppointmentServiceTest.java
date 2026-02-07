package Booking.Appointment.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import Booking.Appointment.Service.AppointmentService;
import Booking.Appointment.model.Appointment;
import Booking.Appointment.model.Student;
import Booking.Appointment.model.Teacher;
import Booking.Appointment.model.User;
import Booking.Appointment.repository.AppointmentRepository;

class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    private Student student;
    private Teacher teacher;
    private Appointment appointment;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        User user1 = new User("student", "pass", "student@example.com", User.Role.student);
        User user2 = new User("teacher", "pass", "teacher@example.com", User.Role.teacher);
        student = new Student(user1, "John Doe", "12345", "CS");
        teacher = new Teacher(user2, "Dr. Smith", "CS", "AI", "Expert in AI");
        appointment = new Appointment(student, teacher, LocalDateTime.now(), "Discuss project");
    }

    @Test
    void testBookAppointment() {
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        Appointment result = appointmentService.bookAppointment(student, teacher, appointment);

        assertNotNull(result);
        assertEquals(student, result.getStudent());
        assertEquals(teacher, result.getTeacher());
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }

    @Test
    void testGetAppointmentsByStudent() {
        List<Appointment> appointments = Arrays.asList(appointment);
        when(appointmentRepository.findByStudent(student)).thenReturn(appointments);

        List<Appointment> result = appointmentService.getAppointmentsByStudent(student);

        assertEquals(1, result.size());
        assertEquals(appointment, result.get(0));
    }

    @Test
    void testApproveAppointment() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));

        appointmentService.approveAppointment(1L);

        assertEquals(Appointment.Status.approved, appointment.getStatus());
        verify(appointmentRepository, times(1)).save(appointment);
    }

    @Test
    void testCancelAppointment() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));

        appointmentService.cancelAppointment(1L);

        assertEquals(Appointment.Status.cancelled, appointment.getStatus());
        verify(appointmentRepository, times(1)).save(appointment);
    }
}