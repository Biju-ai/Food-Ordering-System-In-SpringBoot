package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.entity.UserLogin;
import com._sem.e_comm_for_5sem.repo.UserRepository;
import org.apache.catalina.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;


@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserLogin userLogin =userRepository.findByEmail(username);
        return  new org.springframework.security.core.userdetails.User(
                userLogin.getEmail(),
                userLogin.getPassword(),
                userLogin.getAuthorities()
        );
    }
}
