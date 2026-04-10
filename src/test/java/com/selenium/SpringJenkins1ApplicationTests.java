package com.selenium;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringJenkins1ApplicationTests {
	public static Logger logger = LoggerFactory.getLogger(SpringJenkins1Application.class);

	@Test
	void contextLoads() {
		logger.info("first test executed");
		assertTrue(true);
	}
	
	

}
