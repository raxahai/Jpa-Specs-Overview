package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.config.AppConfig;
import org.example.dao.UserDao;
import org.example.dto.CityCount;
import org.example.entity.Profile;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.service.ProfileService;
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
        UserService userService = context.getBean(UserService.class);
        ProfileService profileService = context.getBean(ProfileService.class);

        System.out.println("Interface you asked for: EntityManagerFactory (from the spec)");
        System.out.println("Object you actually got: " + emf.getClass().getName());

        userService.save(new User("syedrazahaider019@gmail.com", "Raza Haider", "Karachi"));
        userService.save(new User("xyz@gmail.com", "Irteza Haider", "Islamabad"));
        userService.save(new User("mno@gmail.com", "Hussain Haider", "Karachi"));
        User s = new User("pqr@gmail.com", "Sabeen Haider", "Tallinn");
        Profile profile = new Profile("I am a cool guy");
        s.setProfile(profile);
        profile.setUser(s);
        User saved = userService.save(s); // Saving from the inverse side since it has CascadeType.Persist
        printAudit(saved);

        userService.findAllUsers().forEach(System.out::println);

        User p = userService.findByEmail("pqr@gmail.com");
        System.out.println(p);

        userService.groupUsersByCity().forEach(System.out::println);

        userService.findByCity("Karachi").forEach(System.out::println);

        userService.findAllUsers(Sort.by("name").descending())
                .forEach(System.out::println);

        emf.close();
    }

    private static void printAudit(User u) {
        System.out.println(">> created " + u.getCreatedAt() + " by " + u.getCreatedBy());
        System.out.println(">> updated " + u.getUpdatedAt() + " by " + u.getUpdatedBy());
    }
}
