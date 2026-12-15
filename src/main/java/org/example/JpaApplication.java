package org.example;

import jakarta.persistence.EntityManagerFactory;
import org.example.config.AppConfig;
import org.example.entity.User;
import org.example.service.NPlusOneService;
import org.example.service.PostService;
import org.example.service.TagService;
import org.example.service.UserService;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JpaApplication {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        EntityManagerFactory emf = context.getBean(EntityManagerFactory.class);
        UserService userService = context.getBean(UserService.class);
        PostService postService = context.getBean(PostService.class);
        TagService tagService = context.getBean(TagService.class);

        System.out.println("Interface you asked for: EntityManagerFactory (from the spec)");
        System.out.println("Object you actually got: " + emf.getClass().getName());

        // User saved with Profile
        User user = userService.createUserWithProfileWithPostWithTags("raxa.hai@gmail.com",
                "Syed Raza Haider", "Karachi", "I am a cool programmer", "This is default post");

        User user2 = userService.createUserWithProfileWithPostWithTags("irteza@gmail.com",
                "Syed Irteza Haider", "Karachi", "I am a cool finance guy", "This is default post");

        // Creating tags
        tagService.createTags("JAVA", "Jpa", "Spring");

        postService.createPostWithTags(user, "This is a learning post JPA", 1L, 2L);
        postService.createPostWithTags(user, "Java Initials", 1L);

        NPlusOneService nPlusOneService = context.getBean(NPlusOneService.class);
        nPlusOneService.pageWithFetch();
        nPlusOneService.pageThenPosts();
        nPlusOneService.twoStepPage();

        // This should trigger cascade on tags, but it triggers select...delete
        postService.delete(1L);

        Statistics stats = emf.unwrap(SessionFactory.class).getStatistics();
        System.out.println(">> query count: " + stats.getQueryExecutionCount());
        System.out.println(">> entity load count: " + stats.getEntityLoadCount());
        System.out.println(">> entity insert count: " + stats.getEntityInsertCount());
        System.out.println(">> second level cache hit count: " + stats.getSecondLevelCacheHitCount());

        emf.close();
    }

    private static void printAudit(User u) {
        System.out.println(">> created " + u.getCreatedAt() + " by " + u.getCreatedBy());
        System.out.println(">> updated " + u.getUpdatedAt() + " by " + u.getUpdatedBy());
    }
}
