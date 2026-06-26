package com.threads.demo;

import org.apache.poi.util.IOUtils;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		IOUtils.setByteArrayMaxOverride(200_000_000);
		SpringApplication.run(DemoApplication.class, args);
	}
}
