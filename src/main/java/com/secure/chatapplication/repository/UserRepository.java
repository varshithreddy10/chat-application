package com.secure.chatapplication.repository;




import com.secure.chatapplication.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByPhoneNumber(String phoneNumber);
    List<UserEntity> findByPhoneNumberContainingOrUsernameContaining(String phone, String username);
}

