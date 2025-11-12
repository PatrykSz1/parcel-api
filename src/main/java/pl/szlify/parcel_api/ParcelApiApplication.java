package pl.szlify.parcel_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ParcelApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParcelApiApplication.class, args);
	}

}
