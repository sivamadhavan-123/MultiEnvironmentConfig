package com.example.MultiEnvironmentConfig.Repository;

import com.example.MultiEnvironmentConfig.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
}
