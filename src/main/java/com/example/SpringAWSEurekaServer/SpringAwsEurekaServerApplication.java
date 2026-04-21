package com.example.SpringAWSEurekaServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SpringAwsEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAwsEurekaServerApplication.class, args);
	}

}
