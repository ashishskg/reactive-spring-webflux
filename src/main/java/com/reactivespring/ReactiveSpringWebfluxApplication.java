package com.reactivespring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.reactivespring.router"})
public class ReactiveSpringWebfluxApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReactiveSpringWebfluxApplication.class, args);
	}

}
