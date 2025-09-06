package com.feedback.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.feedback.entity.Feedback;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "http://localhost:4200")
public class FeedbackController {

    @PostMapping
    public ResponseEntity<String> submitFeedback(@Valid @RequestBody Feedback feedback) {

        System.out.println("Received feedback: " + feedback.getName() + ", " + feedback.getEmail());
        return new ResponseEntity<>("Feedback submitted successfully", HttpStatus.OK);
    }
}
