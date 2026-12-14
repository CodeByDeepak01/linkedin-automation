
package com.deepcode.linkedinautomation.entity;

import jakarta.persistence.*;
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

    private String recruiterName;

    private String companyName;

    @Column(nullable = false, unique = true)
    private String email;

    private String postUrl;

    private LocalDateTime extractedAt;
}
