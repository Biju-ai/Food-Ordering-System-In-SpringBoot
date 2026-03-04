package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.UserLogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserLogin, Long> {
    UserLogin findByEmail(String email);
}
