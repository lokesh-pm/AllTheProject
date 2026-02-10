package com.cricketInfo.cricyfy.Repository;


import com.cricketInfo.cricyfy.Modules.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}

