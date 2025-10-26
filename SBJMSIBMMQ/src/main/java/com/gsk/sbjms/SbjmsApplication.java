package com.gsk.sbjms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SbjmsApplication {

	public static void main(String[] args) {		
		SpringApplication.run(ControlIbmMQ.class, args);
	}
}
