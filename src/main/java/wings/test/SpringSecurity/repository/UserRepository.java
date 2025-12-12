package wings.test.SpringSecurity.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import wings.test.SpringSecurity.model.User;

public interface UserRepository extends JpaRepository<User,UUID>{
    User findByUsername(String username);
    Boolean existsByUsername(String username);    
}