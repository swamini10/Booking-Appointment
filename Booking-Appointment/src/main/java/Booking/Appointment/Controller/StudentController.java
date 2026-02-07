package Booking.Appointment.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import Booking.Appointment.Service.UserService;
import Booking.Appointment.model.Appointment;
import Booking.Appointment.model.Message;
import Booking.Appointment.model.Student;
import Booking.Appointment.model.Teacher;
import Booking.Appointment.model.User;
import Booking.Appointment.repository.AppointmentRepository;
import Booking.Appointment.repository.MessageRepository;
import Booking.Appointment.repository.StudentRepository;
import Booking.Appointment.repository.TeacherRepository;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private UserService userService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("student", new Student());
        return "student/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Student student, @RequestParam String username, @RequestParam String password, @RequestParam String email) {
        User user = userService.registerUser(username, password, email, User.Role.student);
        student.setUser(user);
        studentRepository.save(student);
        return "redirect:/student/login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "student/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, Model model) {
        if (userService.authenticate(username, password)) {
            // For simplicity, redirect to dashboard
            return "redirect:/student/dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "student/login";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Assume logged in user
        List<Teacher> teachers = teacherRepository.findAll();
        model.addAttribute("teachers", teachers);
        return "student/dashboard";
    }

    @GetMapping("/book/{teacherId}")
    public String bookAppointmentForm(@PathVariable Long teacherId, Model model) {
        Teacher teacher = teacherRepository.findById(teacherId).orElse(null);
        model.addAttribute("teacher", teacher);
        model.addAttribute("appointment", new Appointment());
        return "student/book-appointment";
    }

    @PostMapping("/book/{teacherId}")
    public String bookAppointment(@PathVariable Long teacherId, @ModelAttribute Appointment appointment) {
        Teacher teacher = teacherRepository.findById(teacherId).orElse(null);
        // Assume current student
        User student = studentRepository.findAll().get(0); // Placeholder
        appointment.setTeacher(teacher);
        appointment.setStudent(student);
        appointmentRepository.save(appointment);
        return "redirect:/student/dashboard";
    }

    @GetMapping("/send-message/{receiverId}")
    public String sendMessageForm(@PathVariable Long receiverId, Model model) {
        User receiver = userService.findByUsername("someuser").orElse(null); // Placeholder
        model.addAttribute("receiver", receiver);
        model.addAttribute("message", new Message());
        return "student/send-message";
    }

    @PostMapping("/send-message/{receiverId}")
    public String sendMessage(@PathVariable Long receiverId, @ModelAttribute Message message) {
        User sender = userService.findByUsername("studentuser").orElse(null); // Placeholder
        User receiver = userService.findByUsername("teacheruser").orElse(null); // Placeholder
        message.setSender(sender);
        message.setReceiver(receiver);
        messageRepository.save(message);
        return "redirect:/student/dashboard";
    }
}