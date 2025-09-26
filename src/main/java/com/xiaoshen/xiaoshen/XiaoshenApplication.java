package com.xiaoshen.xiaoshen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class XiaoshenApplication {

	public static void main(String[] args) {
		SpringApplication.run(XiaoshenApplication.class, args);
	}

}
