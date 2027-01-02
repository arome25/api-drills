package com.example.job_postings;

import com.example.job_postings.model.JobPosting;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
@ConfigurationPropertiesScan
public class JobPostingsApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobPostingsApplication.class, args);
	}

	@Bean
	@Profile("!e3")
	CommandLineRunner initialData(JobPostingRepository repository) {
		return args -> {
			repository.addJob(new JobPosting(
					UUID.randomUUID(),
					"SomeJob1",
					"SomeCompany1",
					123456,
					LocalDate.now(),
					Instant.now()
			));

			repository.addJob(new JobPosting(
					UUID.randomUUID(),
					"SomeJob2",
					"SomeCompany2",
					654321,
					LocalDate.now(),
					Instant.now()
			));
		};
	}
}
