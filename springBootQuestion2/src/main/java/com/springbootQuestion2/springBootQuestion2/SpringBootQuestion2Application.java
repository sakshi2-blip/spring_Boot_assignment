package com.springbootQuestion2.springBootQuestion2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootQuestion2Application implements CommandLineRunner {

	@Value("${app.name}")
	private String name;

	@Value("${app.version}")
	private String version;

	@Value("${app.owner}")
	private String owner;
	public static void main(String[] args) {

		SpringApplication.run(SpringBootQuestion2Application.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("App Name: " + name);
		System.out.println("Version : " + version);
		System.out.println("Owner   : " + owner);
	}

}
