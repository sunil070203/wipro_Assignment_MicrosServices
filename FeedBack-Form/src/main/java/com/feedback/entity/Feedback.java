package com.feedback.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Feedback {

	
	 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	  
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Subject is required")
    @Size(max = 40, message = "Subject cannot exceed 40 characters")
    private String subject;

    @NotBlank(message = "Comment is required")
    @Size(max = 350, message = "Comment cannot exceed 350 characters")
    private String comments;

    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}

