package com.maincrafts.contact;

import org.springframework.web.bind.annotation.*;

/**
 * REST Controller that handles form submissions from the frontend.
 *
 * Endpoint : POST http://localhost:8080/contact
 * Params   : name, email, message  (application/x-www-form-urlencoded)
 *
 * On success it prints the data to the console and returns a
 * confirmation string back to the caller.
 */
@RestController
@CrossOrigin(origins = "*")          // allows the HTML file to call this API
public class ContactController {

    /**
     * Receives the contact form POST request.
     *
     * @param name    submitter's full name
     * @param email   submitter's email address
     * @param message free-text message from the user
     * @return plain-text confirmation shown in the browser / fetch response
     */
    @PostMapping("/contact")
    public String handleContact(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String message) {

        // ── Print to console (no DB yet – Task 1 requirement) ──────────────
        System.out.println("==============================================");
        System.out.println(" NEW CONTACT FORM SUBMISSION");
        System.out.println("==============================================");
        System.out.println(" Name    : " + name);
        System.out.println(" Email   : " + email);
        System.out.println(" Message : " + message);
        System.out.println("==============================================");

        return "Form submitted successfully! We'll get back to you at " + email;
    }

    /**
     * Optional: serve a simple health-check so you can verify the
     * backend is running before testing the form.
     *
     * GET http://localhost:8080/health
     */
    @GetMapping("/health")
    public String health() {
        return "Backend is up and running!";
    }
}
