package com.theekshanaa.blog.rest.api.repository;

import com.theekshanaa.blog.rest.api.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

// https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);
}

