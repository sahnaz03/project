package com.example.scope_india.controller;

import com.example.scope_india.model.Register;
import com.example.scope_india.repository.RegisterRepository;
import com.example.scope_india.service.emailService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
public class LoginController {

    @Autowired
    private emailService emailService;

    @Autowired
    private RegisterRepository studentRepository;

    private String generatedOtp;

    // store logged user temporarily
    private Register loggedStudent;

    // ===============================
    // OPEN LOGIN PAGE
    // ===============================
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ===============================
    // NORMAL LOGIN
    // ===============================
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password, HttpSession session,
                          Model model) {

        Register student =
                studentRepository.findByUsernameAndPassword(username, password);

        if (student != null) {

            session.setAttribute("loggedUser", student);   // save logged user

            return "redirect:/dashboard";

        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }

    // ===============================
    // SEND OTP
    // ===============================
    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam("email") String email,
                          Model model) {

        generatedOtp =
                String.valueOf((int) (Math.random() * 900000) + 100000);

        emailService.sendOtpEmail(email, generatedOtp);

        model.addAttribute("email", email);
        model.addAttribute("msg", "OTP sent successfully");

        return "verify-otp";
    }

    // ===============================
    // VERIFY OTP
    // ===============================
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam("otp") String otp,
                            @RequestParam("email") String email,
                            @RequestParam("newUsername") String newUsername,
                            @RequestParam("newPassword") String newPassword,
                            Model model,
                            HttpSession session) {

        if (otp.equals(generatedOtp)) {

            // find student using email
            Register student =
                    studentRepository.findByEmail(email);

            if (student != null) {

                // save username & password
                student.setUsername(newUsername);
                student.setPassword(newPassword);

                // update database
                studentRepository.save(student);

                // login automatically
                session.setAttribute("loggedUser", student);

                return "redirect:/dashboard";
            }

            model.addAttribute("error", "Student not found");
            return "verify-otp";

        } else {

            model.addAttribute("error", "Invalid OTP");

            return "verify-otp";
        }
    }

    // ===============================
    // DASHBOARD
    // ===============================
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Register user =
                (Register) session.getAttribute("loggedUser");

        if(user == null){
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "dashboard";
    }
    @GetMapping("/editProfile")
    public String editProfile(HttpSession session, Model model) {

        Register user = (Register) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "EditProfile";
    }
    @PostMapping("/updateProfile")
    public String updateProfile(@RequestParam String fullName,
                                @RequestParam String email,
                                @RequestParam String mobile,
                                @RequestParam String education,
                                @RequestParam String city,
                                // @RequestParam("imageFile") MultipartFile file,
                                HttpSession session) throws IOException {

        Register user = (Register) session.getAttribute("loggedUser");

        user.setName(fullName);
        user.setEmail(email);
        user.setNumber(mobile);
        user.setDegree(education);
        user.setCity(city);



        studentRepository.save(user);

        session.setAttribute("loggedUser", user); // update session

        return "redirect:/dashboard";
    }
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

}