package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.dto.CityCount;
import org.example.entity.User;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public User find(Long id) {
        User user = em.find(User.class, id);
        System.out.println("Found user: " + user);
        return user;
    }

    @Transactional(readOnly = true)
    public List<User> findAllUsers() {
        return em.createQuery("select u from User u", User.class).getResultList();
    }

    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return em.createQuery("select u from User u where u.email = :email", User.class)
                .setParameter("email", email)
                .getSingleResult();

    }

    @Transactional(readOnly = true)
    public List<CityCount> groupUsersByCity() {
        return em.createQuery("select u.city, count(*) from User u group by u.city", CityCount.class)
                .getResultList();

    }

    @Transactional
    public void save(User u) {
        System.out.println("Resource persist starts");
        em.persist(u);
        System.out.println("Transaction committed");
    }

    public void createThanFail(User u) {
        em.persist(u);
        em.flush();
        throw new IllegalStateException("Something went wrong");
    }
}
