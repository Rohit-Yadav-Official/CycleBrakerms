package com.CycleBrakerms.CycleBrakerms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class CycleBrakermsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CycleBrakermsApplication.class, args);
	}

}
