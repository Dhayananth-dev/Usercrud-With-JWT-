package revolution.login.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import revolution.login.dao.Users;

public interface UserRepo extends JpaRepository<Users, Long> {
   Optional<Users> findByEmail(String email);
}
