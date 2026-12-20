package com.megha.a01hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionService;

@SpringBootApplication
public class A01HelloApplication {

	public static void main(String[] args) {
		SpringApplication.run(A01HelloApplication.class, args);
	}

	@Bean
	SessionService sessionService() {
		return DefaultSessionService.builder()
				.sessionRepository(InMemorySessionRepository.builder().build())
				.build();
	}

}
