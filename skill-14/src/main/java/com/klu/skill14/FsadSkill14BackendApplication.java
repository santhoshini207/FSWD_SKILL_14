package com.klu.skill14;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import com.klu.skill14.entity.User;
import com.klu.skill14.repository.UserRepository;

@SpringBootApplication
public class FsadSkill14BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FsadSkill14BackendApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UserRepository repo) {
        return args -> {
            if(repo.count() == 0) {
                User u1 = new User();
                u1.setUsername("vishnu");
                u1.setPassword("123");
                u1.setEmail("vishnu@gmail.com");

                User u2 = new User();
                u2.setUsername("sai");
                u2.setPassword("456");
                u2.setEmail("sai@gmail.com");

                repo.save(u1);
                repo.save(u2);

                System.out.println("Users inserted successfully!");
            }
        };
    }
}