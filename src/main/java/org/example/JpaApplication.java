package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.dao.UserDao;
import org.example.dto.CityCount;
import org.example.entity.User;

import java.util.List;

public class JpaApplication {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-overview");
        UserDao userDao = new UserDao(emf);
        System.out.println("Interface you asked for: EntityManagerFactory (from the spec)");
        System.out.println("Object you actually got: " + emf.getClass().getName());

        userDao.save(new User("syedrazahaider019@gmail.com", "Raza Haider", "Karachi"));
        userDao.save(new User("xyz@gmail.com", "Irteza Haider", "Islamabad"));
        userDao.save(new User("mno@gmail.com", "Hussain Haider", "Karachi"));
        userDao.save(new User("pqr@gmail.com", "Sabeen Haider", "Tallinn"));

        userDao.findAllUsers().forEach(System.out::println);

        User u = userDao.findByEmail("pqr@gmail.com");
        System.out.println(u);

        userDao.groupUsersByCity().forEach(System.out::println);


        emf.close();
    }
}
