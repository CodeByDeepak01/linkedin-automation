package com.deepcode.linkedinautomation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class LinkedinAutomationApplication {

	public static void main(String[] args) {
		SpringApplication.run(LinkedinAutomationApplication.class, args);
	}

}
