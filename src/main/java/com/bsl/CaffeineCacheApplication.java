package com.bsl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.List;

import com.bsl.model.Employee;
import com.bsl.model.Product;
import com.bsl.repo.EmployeeRepository;
import com.bsl.repo.ProductRepository;

@SpringBootApplication
public class CaffeineCacheApplication {

	public static void main(String[] args) {
		SpringApplication.run(CaffeineCacheApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadSampleData(EmployeeRepository employeeRepo, ProductRepository productRepo) {
		return args -> {
			// Insert sample employees if none exist
			if (employeeRepo.count() == 0) {
				var e1 = new Employee();
				e1.setName("Alice Developer");
				e1.setEmail("alice.developer@example.com");
				e1.setDepartment("Engineering");
				e1.setSalary(new BigDecimal("75000.00"));

				var e2 = new Employee();
				e2.setName("Bob Manager");
				e2.setEmail("bob.manager@example.com");
				e2.setDepartment("Management");
				e2.setSalary(new BigDecimal("90000.00"));

				employeeRepo.saveAll(List.of(e1, e2));
			}

			// Insert sample products if none exist
			if (productRepo.count() == 0) {
				var p1 = new Product();
				p1.setName("Coffee Mug");
				p1.setDescription("Ceramic mug, 350ml");
				p1.setPrice(new BigDecimal("9.99"));

				var p2 = new Product();
				p2.setName("Notebook");
				p2.setDescription("Hardcover notebook, 200 pages");
				p2.setPrice(new BigDecimal("14.50"));

				productRepo.saveAll(List.of(p1, p2));
			}
		};
	}

}
