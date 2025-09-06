package com.todo.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public ResponseEntity<Map<String, Object>> handleError(HttpServletRequest request) {
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        String errorMessage = (String) request.getAttribute("javax.servlet.error.message");

        Map<String, Object> response = new HashMap<>();
        response.put("status", statusCode != null ? statusCode : HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("error", errorMessage != null ? errorMessage : "Unexpected error occurred");
        response.put("message", "Custom error response from server");

        return ResponseEntity.status(response.get("status") instanceof Integer ? (Integer) response.get("status") : HttpStatus.INTERNAL_SERVER_ERROR.value())
                .body(response);
    }

    // Optional: Override getErrorPath() if using Spring Boot 2.x; deprecated in 3.x
}
