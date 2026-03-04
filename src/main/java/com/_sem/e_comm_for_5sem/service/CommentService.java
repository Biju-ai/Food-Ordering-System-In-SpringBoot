package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.dto.Request.CommentDto;
import com._sem.e_comm_for_5sem.entity.Comment;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import com._sem.e_comm_for_5sem.repo.CommentRepo;
import com._sem.e_comm_for_5sem.repo.UserRepository;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepo commentRepo;
    private final UserRepository userRepository;

    public CommentService(CommentRepo commentRepo, UserRepository userRepository) {
        this.commentRepo = commentRepo;
        this.userRepository = userRepository;
    }

    public ApiResponce<?> comment(CommentDto commentDto, Principal principal) {
        UserLogin userLogin = userRepository.findByEmail(principal.getName());
        if (userLogin == null) {
            return RequestApi.error(0, "User not found");
        }

        // Create a new comment if none exists
        Comment comment = new Comment();
        comment.setComment(commentDto.getComment());
        comment.setTableNumber(commentDto.getTableNumber());
        comment.setPostedAt(LocalDateTime.now());
        comment.setUserLogin(userLogin);
        comment.setUserEmail(userLogin.getEmail());
        commentRepo.save(comment);

        return RequestApi.success(1, "Your comment has been posted.");
    }

    public ApiResponce<?> listOFComment(){
        List<Comment> commentList = commentRepo.findAll();
        return RequestApi.success(1, "Your comment has been posted.", commentList);
    }
}
