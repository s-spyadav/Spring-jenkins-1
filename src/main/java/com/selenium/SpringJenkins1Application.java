package com.selenium;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SpringJenkins1Application {

	public static Logger logger = LoggerFactory.getLogger(SpringJenkins1Application.class);

	@PostConstruct
	public  void init(){
		logger.info("Appication main method executed..");
	}

	public static void main(String[] args) {
		logger.info("Appication main method executed..");
		SpringApplication.run(SpringJenkins1Application.class, args);
	}

}
