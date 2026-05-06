package com.iluminacao.iluminacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IluminacaoApplication {

	public static void main(String[] args) {
		SpringApplication.run(IluminacaoApplication.class, args);
		System.out.println("http://localhost:8080/api/iluminacao");
	}

}
