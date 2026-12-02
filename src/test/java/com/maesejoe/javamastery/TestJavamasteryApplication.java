package com.maesejoe.javamastery;

import org.springframework.boot.SpringApplication;

public class TestJavamasteryApplication {

	public static void main(String[] args) {
		SpringApplication.from(JavamasteryApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
