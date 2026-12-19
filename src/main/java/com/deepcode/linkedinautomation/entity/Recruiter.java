
package com.deepcode.linkedinautomation.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "recruiters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 150)
    private String recruiterName;

    @Size(max = 150)
    private String companyName;

    @NotBlank(message = "Recruiter email cannot be empty")
    @Email(message = "Please provide a valid email address")
    @Size(max = 254, message = "Email is too long")
    @Column(nullable = false, unique = true)
    private String email;

    private String postUrl;

    private LocalDateTime extractedAt;
}
