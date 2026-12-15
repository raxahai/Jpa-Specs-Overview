package org.example.repository;

import org.example.dto.CityCount;
import org.example.entity.User;
import org.hibernate.annotations.BatchSize;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query(value = "select u.city, count(*) from User u group by u.city")
    List<CityCount> groupUsersByCity();

    Page<User> findByCity(String city, Pageable pageable);

    @Query(value = "select u from User u left join fetch u.posts",
            countQuery = "select count(u) from User u")
    @BatchSize(size = 20)
    Page<User> pageWithPosts(Pageable pageable);

    @Query("select u.id from User u order by u.name")
    Page<Long> pageUserIds(Pageable pageable);

    @Query("select u from User u left join fetch u.posts where u.id in :ids order by u.name")
    List<User> findWithPostsByIds(@Param("ids") List<Long> ids);
}
