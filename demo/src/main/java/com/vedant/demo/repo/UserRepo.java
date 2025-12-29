package com.vedant.demo.repo;

import com.vedant.demo.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepo extends JpaRepository<AppUser,Long> {





    Optional<Object> findByUsername(String username);
}
