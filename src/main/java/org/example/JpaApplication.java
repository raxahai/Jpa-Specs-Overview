package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.config.AppConfig;
import org.example.dao.UserDao;
import org.example.dto.CityCount;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

public class JpaApplication {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        EntityManagerFactory emf = context.getBean(EntityManagerFactory.class);
        UserRepository userRepository = context.getBean(UserRepository.class);

        System.out.println("Interface you asked for: EntityManagerFactory (from the spec)");
        System.out.println("Object you actually got: " + emf.getClass().getName());

        userRepository.save(new User("syedrazahaider019@gmail.com", "Raza Haider", "Karachi"));
        userRepository.save(new User("xyz@gmail.com", "Irteza Haider", "Islamabad"));
        userRepository.save(new User("mno@gmail.com", "Hussain Haider", "Karachi"));
        userRepository.save(new User("pqr@gmail.com", "Sabeen Haider", "Tallinn"));

        userRepository.findAll().forEach(System.out::println);

        User u = userRepository.findByEmail("pqr@gmail.com").orElseThrow();
        System.out.println(u);

        userRepository.groupUsersByCity().forEach(System.out::println);

        userRepository.findByCity("Karachi", PageRequest.of(0,5))
                .forEach(System.out::println);

        userRepository.findAll(Sort.by("name").descending())
                        .forEach(System.out::println);

        emf.close();
    }
}
