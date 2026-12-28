package com.aung.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.aung.employee.entity.repo.EmployeeRepoBaseImpl;

@SpringBootApplication
@EnableJpaRepositories(repositoryBaseClass = EmployeeRepoBaseImpl.class)
public class EmployeeApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApplication.class, args);
	}

}
