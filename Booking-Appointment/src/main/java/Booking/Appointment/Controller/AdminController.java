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

import Booking.Appointment.Service.AppointmentService;
import Booking.Appointment.Service.MessageService;
import Booking.Appointment.Service.UserService;
import Booking.Appointment.model.Appointment;
import Booking.Appointment.model.Student;
import Booking.Appointment.model.Teacher;
import Booking.Appointment.model.User;
import Booking.Appointment.repository.AppointmentRepository;
import Booking.Appointment.repository.MessageRepository;
import Booking.Appointment.repository.StudentRepository;
import Booking.Appointment.repository.TeacherRepository;
import Booking.Appointment.repository.UserRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private MessageService messageService;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Add data to model
        List<User> pendingUsers = userRepository.findAll().stream()
                .filter(user -> !user.getIsApproved())
                .toList();
        model.addAttribute("pendingUsers", pendingUsers);
        model.addAttribute("teachers", teacherRepository.findAll());
        model.addAttribute("appointments", appointmentRepository.findAll());
        model.addAttribute("messages", messageRepository.findAll());
        return "admin/dashboard";
    }

    @PostMapping("/approve/{userId}")
    public String approveUser(@PathVariable Long userId) {
        userService.approveUser(userId);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/add-teacher")
    public String addTeacherForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "admin/add-teacher";
    }

    @PostMapping("/add-teacher")
    public String addTeacher(@ModelAttribute Teacher teacher, @RequestParam String username, @RequestParam String password, @RequestParam String email) {
        User user = userService.registerUser(username, password, email, User.Role.teacher);
        teacher.setUser(user);
        teacherRepository.save(teacher);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/edit-teacher/{id}")
    public String editTeacherForm(@PathVariable Long id, Model model) {
        Teacher teacher = teacherRepository.findById(id).orElse(null);
        if (teacher != null) {
            model.addAttribute("teacher", teacher);
            return "admin/edit-teacher";
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/update-teacher")
    public String updateTeacher(@ModelAttribute Teacher teacher) {
        teacherRepository.save(teacher);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/delete-teacher/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/schedule-appointment")
    public String scheduleAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("teachers", teacherRepository.findAll());
        model.addAttribute("students", studentRepository.findAll());
        return "admin/schedule-appointment";
    }

    @PostMapping("/schedule-appointment")
    public String scheduleAppointment(@ModelAttribute Appointment appointment, @RequestParam Long teacherId, @RequestParam Long studentId) {
        Teacher teacher = teacherRepository.findById(teacherId).orElse(null);
        User studentUser = userRepository.findById(studentId).orElse(null);
        Student student = (studentUser instanceof Student) ? (Student) studentUser : null;
        if (teacher != null && student != null) {
            appointmentService.bookAppointment(student, teacher, appointment);
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/approve-appointment/{id}")
    public String approveAppointment(@PathVariable Long id) {
        appointmentService.approveAppointment(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/cancel-appointment/{id}")
    public String cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return "redirect:/admin/dashboard";
    }
}