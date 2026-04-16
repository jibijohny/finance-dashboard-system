package com.finance.in;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.finance.in.entity.User;
import com.finance.in.repository.UserRepository;

@SpringBootApplication
public class FinanceDashboardSystemApplication 
{

	public static void main(String[] args) 
	{
		SpringApplication.run(FinanceDashboardSystemApplication.class, args);
	}
		/*@Bean
		CommandLineRunner init(UserRepository repo) 
		{
		    return args -> 
		    {
		        if (repo.findByEmail("admin@gmail.com").isEmpty()) 
		        {

		            User admin = new User();
		            admin.setName("Admin");
		            admin.setEmail("admin@gmail.com");
		            admin.setPassword("1234");
		            admin.setRole("ADMIN");   // ✅ admin role
		            admin.setActive(true);
		            repo.save(admin);
		        }
		    };
		}*/
}

