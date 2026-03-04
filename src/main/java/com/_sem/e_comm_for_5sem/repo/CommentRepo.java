package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.Comment;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepo extends JpaRepository<Comment,Long> {

    Comment findByUserLogin(UserLogin userLogin);


}
