package com.btg.fondos;

import org.springframework.boot.SpringApplication;

public class TestFondosApplication {

	public static void main(String[] args) {
		SpringApplication.from(FondosApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
