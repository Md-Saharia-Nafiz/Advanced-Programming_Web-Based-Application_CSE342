package com.bloodlink.controller;

import com.bloodlink.model.AppUser;
import com.bloodlink.repo.UserRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.ThreadLocalRandom;

@Controller
public class AuthController {

    private final UserRepo users;

    public AuthController(UserRepo users) {
        this.users = users;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Step 1: receive the credentials and show the separate security page.
    @PostMapping("/login/prepare")
    public String prepareLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        // First verify username and password
        AppUser user = users.findByUsername(username).orElse(null);

        if (user == null || user.password == null
                || !user.password.equals(password)) {

            model.addAttribute("error",
                    "Please correctly type your username and password.");
            model.addAttribute("username", username);
            return "login";
        }

        // Credentials are correct, now show CAPTCHA
        session.setAttribute("pendingLoginUsername", username);

        createChallenge(session, model);
        return "captcha";
    }

    // Step 2: verify the checkbox and arithmetic challenge before signing in.
    @PostMapping("/login/verify")
    public String verifyLogin(
            @RequestParam(name = "robotCheck", required = false) String robotCheck,
            @RequestParam(name = "captchaAnswer", required = false) String captchaAnswer,
            HttpSession session,
            Model model) {

        Object expectedAnswer = session.getAttribute("captchaAnswer");

        boolean captchaValid = "on".equals(robotCheck)
                && expectedAnswer != null
                && captchaAnswer != null
                && captchaAnswer.trim().equals(String.valueOf(expectedAnswer));

        // Challenge can only be used once
        session.removeAttribute("captchaAnswer");

        if (!captchaValid) {
            model.addAttribute("error",
                    "Verification was not successful. Please try the new question.");

            createChallenge(session, model);
            return "captcha";
        }

        String username = (String) session.getAttribute("pendingLoginUsername");
        session.removeAttribute("pendingLoginUsername");

        if (username == null) {
            return "redirect:/login";
        }

        AppUser user = users.findByUsername(username).orElse(null);

        if (user == null) {
            return "redirect:/login";
        }

        session.setAttribute("user", user);

        return "redirect:/";
    }

    private void createChallenge(HttpSession session, Model model) {
        int a = ThreadLocalRandom.current().nextInt(1, 10);
        int b = ThreadLocalRandom.current().nextInt(1, 10);
        int operation = ThreadLocalRandom.current().nextInt(3);
        Object previousOperation = session.getAttribute("captchaOperation");

        // Avoid showing the same operation twice in a row.
        if (previousOperation instanceof Integer previous) {
            while (operation == previous) {
                operation = ThreadLocalRandom.current().nextInt(3);
            }
        }

        session.setAttribute("captchaOperation", operation);
        String question;
        int answer;

        switch (operation) {
            case 0 -> {
                question = a + " + " + b;
                answer = a + b;
            }
            case 1 -> {
                int high = Math.max(a, b);
                int low = Math.min(a, b);
                question = high + " − " + low;
                answer = high - low;
            }
            default -> {
                question = a + " × " + b;
                answer = a * b;
            }
        }

        session.setAttribute("captchaAnswer", answer);
        model.addAttribute("captchaQuestion", question);
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}