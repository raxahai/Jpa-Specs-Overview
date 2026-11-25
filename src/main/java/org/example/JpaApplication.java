package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.config.AppConfig;
import org.example.dao.UserDao;
import org.example.dto.CityCount;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class JpaApplication {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        EntityManagerFactory emf = context.getBean(EntityManagerFactory.class);
        UserService userService = context.getBean(UserService.class);

        System.out.println("Interface you asked for: EntityManagerFactory (from the spec)");
        System.out.println("Object you actually got: " + emf.getClass().getName());

        userService.save(new User("syedrazahaider019@gmail.com", "Raza Haider", "Karachi"));
        userService.save(new User("xyz@gmail.com", "Irteza Haider", "Islamabad"));
        userService.save(new User("mno@gmail.com", "Hussain Haider", "Karachi"));
        userService.save(new User("pqr@gmail.com", "Sabeen Haider", "Tallinn"));

        userService.findAllUsers().forEach(System.out::println);

        User u = userService.findByEmail("pqr@gmail.com");
        System.out.println(u);

        userService.groupUsersByCity().forEach(System.out::println);

        try {
            userService.createThanFail(new User("test", "Testing", "XYZ"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        User x = userService.findByEmail("test");
        System.out.println(x);

        emf.close();
    }
}
