package com.theekshanaa.blog.rest.api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter // Generates all getters
@Setter // Generates all setters
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Post title must not be empty")
    @Size(min = 2, message = "Post title must be at least 2 characters long")
    @Column(name = "title", nullable = false)
    private String title;

    @NotEmpty(message = "Post description must not be empty")
    @Size(min = 10, message = "Post description must be at least 10 characters long")
    @Column(name = "description", nullable = false)
    private String description;

    @NotEmpty(message = "Post content must not be empty")
    @Size(min = 10, message = "Post content must be at least 10 characters long")
    @Column(name = "content", nullable = false)
    private String content;

    @OneToMany(
            mappedBy = "post",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Comment> comments = new HashSet<>();

    // ALL MANUAL GETTERS AND SETTERS REMOVED - Lombok handles them now!
}
