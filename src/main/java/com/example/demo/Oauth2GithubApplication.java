package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.eya.oauth2.config", "com.eya.oauth2.controller"})
public class Oauth2GithubApplication {

	public static void main(String[] args) {
		SpringApplication.run(Oauth2GithubApplication.class, args);
	}

}
