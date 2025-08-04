package com.example.dhruviTest.dhruviTest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication(scanBasePackages = { "com.example.dhruviTest.dhruviTest" })
public class DhruviTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(DhruviTestApplication.class, args);
	}

}
