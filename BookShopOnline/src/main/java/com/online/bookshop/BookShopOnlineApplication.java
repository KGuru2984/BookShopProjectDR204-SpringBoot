package com.online.bookshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;

@ComponentScan(basePackages = "com.online")

@EnableAsync
@SpringBootApplication
public class BookShopOnlineApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookShopOnlineApplication.class, args);
	}

}
