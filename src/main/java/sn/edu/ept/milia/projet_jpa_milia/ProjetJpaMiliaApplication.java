package sn.edu.ept.milia.projet_jpa_milia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import sn.edu.ept.milia.projet_jpa_milia.config.DotenvLoader;

@SpringBootApplication
public class ProjetJpaMiliaApplication {

	public static void main(String[] args) {
		DotenvLoader.load();
		SpringApplication.run(ProjetJpaMiliaApplication.class, args);
	}

}
