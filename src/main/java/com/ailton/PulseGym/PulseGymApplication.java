package com.ailton.PulseGym;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
		MongoAutoConfiguration.class,
		MongoDataAutoConfiguration.class,
		MongoRepositoriesAutoConfiguration.class,
		RedisAutoConfiguration.class,
		RedisRepositoriesAutoConfiguration.class
})
public class PulseGymApplication {

	public static void main(String[] args) {
		SpringApplication.run(PulseGymApplication.class, args);
	}

}
