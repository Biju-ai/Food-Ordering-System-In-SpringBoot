package com._sem.e_comm_for_5sem.controller;

import com._sem.e_comm_for_5sem.dto.Request.*;
import com._sem.e_comm_for_5sem.dto.Responce.ModifyUserdetail;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import com._sem.e_comm_for_5sem.repo.CommentRepo;
import com._sem.e_comm_for_5sem.repo.UserRepository;
import com._sem.e_comm_for_5sem.service.CommentService;
import com._sem.e_comm_for_5sem.service.UserService;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;


@RestController
@RequestMapping("/api/user")
@Slf4j
public class UserController {
    private final UserService userService;
    private final CommentService commentService;
    public UserController(UserService userService, CommentService commentService) {
        this.userService = userService;
        this.commentService = commentService;
    }


    @PostMapping("/userInsert")
    public ResponseEntity<?> insertUser(@RequestBody UserDetailRequest userDetailRequest) {
        return userService.insertUser(userDetailRequest);
    }
    @PostMapping("/findAll")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ApiResponce<?> findAll() {
        return userService.UserList();
    }
    @PostMapping("/deleteById")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ApiResponce<?> deleteById(@RequestBody UserDeleteById userDeleteById) {
        return userService.deleteUser(userDeleteById);
    }
    @PostMapping("/modfiyUserDetail")
    public ApiResponce<?> modfiyUserDetail(@RequestBody ModifyUserdetail modifyUserDetail) {
        return userService.updateUser(modifyUserDetail);
    }
    @PostMapping("/login")
    public ApiResponce<?> login(@RequestBody LoginDto loginDto) {
        return userService.login(loginDto);
    }
    @PostMapping("/profile")
    public ApiResponce<?> profile(Principal principal) {
        log.info("Principal :{}",String.valueOf(principal));
        log.info(principal.getName());
        return userService.profile(principal);
    }
    @PostMapping("/address")
    public ApiResponce<?> address(@RequestBody AddressRequest addressRequest,Principal principal) {
        return  userService.address(addressRequest,principal);
    }
    @PostMapping("/comment")
    public ApiResponce<?> comment(@RequestBody CommentDto commentDto,Principal principal) {
        return commentService.comment(commentDto,principal);
    }
    @PostMapping("/listComment")
    public ApiResponce<?> listComment(){
        return commentService.listOFComment();
    }
}
