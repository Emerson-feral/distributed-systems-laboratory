package com.distributedsystems.userSevice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.distributedsystems.security_spring_boot_starter.config.SecurityConfig;

@SpringBootApplication
@Import(SecurityConfig.class)
public class UserSeviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserSeviceApplication.class, args);
	}

}
