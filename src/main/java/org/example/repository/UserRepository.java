package org.example.repository;

import org.example.dto.CityCount;
import org.example.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query(value = "select u.city, count(*) from User u group by u.city")
    List<CityCount> groupUsersByCity();

    Page<User> findByCity(String city, Pageable pageable);
}
