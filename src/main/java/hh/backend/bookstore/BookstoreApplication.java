package hh.backend.bookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import hh.backend.bookstore.domain.bookEntity;

@SpringBootApplication
public class BookstoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookstoreApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(bookEntity repository){
		return (args) -> {
			bookEntity b1 = new bookEntity("Kolme kettua", "Kalle Koskinen", 2009, 8787333, 19);
			bookEntity b2 = new bookEntity("Salaatti kirja", "Johanna Toivola", 2023, 6787331, 24);
		repository.save(b1);
		repository.save(b2);
		};
	}
}
