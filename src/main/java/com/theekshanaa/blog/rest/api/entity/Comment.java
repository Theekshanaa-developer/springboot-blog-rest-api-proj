package com.theekshanaa.blog.rest.api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter // Generates all getters automatically
@Setter // Generates all setters automatically
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String body;

    @JsonIgnore // Prevents infinite JSON loop (500 Error)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    // ALL MANUAL GETTERS AND SETTERS REMOVED - Lombok handles them now!
}
