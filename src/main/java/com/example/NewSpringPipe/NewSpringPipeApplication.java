package com.example.NewSpringPipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class NewSpringPipeApplication {
@GetMapping("/get")
public String Msg() {
return "Welcome to Klh";
}
	public static void main(String[] args) {
		SpringApplication.run(NewSpringPipeApplication.class, args);
	}

}
