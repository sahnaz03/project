
package com.example.scope_india.repository;
import com.example.scope_india.model.Register;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface RegisterRepository extends JpaRepository<Register, Long> { // Use your actual Entity name

    // Find a user by their email (for sending OTP)
    Register findByEmail(String email);

    // Find a user by username and password (for standard login)
    Register findByUsernameAndPassword(String username, String password);
}