package org.example.repository;

import org.example.entity.Post;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByAuthorEmail(String email);

    @Query("select p from Post p where p.author.city = :city")
    List<Post> postsFromCity(@Param("city") String city);

//    @Query("select p from Post p join fetch p.author u left join fetch u.profile left join fetch p.tags")
    @EntityGraph(attributePaths = {"author","author.profile","tags"})
    List<Post> findAllWithTagsBy();
}
