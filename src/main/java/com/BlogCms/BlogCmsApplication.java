package com.BlogCms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
//@EntityScan(basePackages = "com.BlogCms.entity")
public class BlogCmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogCmsApplication.class, args);
	}

}
