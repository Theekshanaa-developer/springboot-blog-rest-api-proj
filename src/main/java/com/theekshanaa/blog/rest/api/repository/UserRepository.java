package com.theekshanaa.blog.rest.api.repository;

import com.theekshanaa.blog.rest.api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // This method is required by your CustomUserDetailService
    // It allows users to log in using either their username OR their email


    // These will be very useful for your Registration/Signup logic later
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
