package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.transaction.TransactionManager;
import org.example.dto.CityCount;
import org.example.entity.User;

import java.util.List;

public class UserDao {
    private final EntityManagerFactory emf;

    public UserDao(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public User find(Long id) {
        try (EntityManager em = emf.createEntityManager()) {
            User user = em.find(User.class, id);
            System.out.println("Found user: " + user);
            return user;
        }
    }

    public List<User> findAllUsers() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select u from User u", User.class).getResultList();
        }
    }

    public User findByEmail(String email) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select u from User u where u.email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();
        }
    }

    public List<CityCount> groupUsersByCity() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("select u.city, count(*) from User u group by u.city", CityCount.class)
                    .getResultList();
        }
    }

    public void save(User u) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            System.out.println("Transaction started");
            tx.begin();
            System.out.println("Resource persist starts");
            em.persist(u);
            System.out.println("Transaction committed");
            tx.commit();
        } catch (Exception e) {
            System.out.println("Transaction rollback");
            tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
