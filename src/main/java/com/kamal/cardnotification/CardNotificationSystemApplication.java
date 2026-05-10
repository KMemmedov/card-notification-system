package com.kamal.cardnotification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class CardNotificationSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardNotificationSystemApplication.class, args);
	}

}
