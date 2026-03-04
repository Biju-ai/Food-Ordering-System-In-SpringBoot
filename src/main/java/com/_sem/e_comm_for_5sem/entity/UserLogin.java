package com._sem.e_comm_for_5sem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="user_detail")
public class    UserLogin implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="first_name",nullable = false ,length=50)
    private String firstname;

    @Column(name ="lase_name",nullable = false ,length=50)
    private String lastname;

    @Column(name ="email",nullable = false ,length=100,unique = true)
    private String email;

    @Column(name="phone_number",nullable = false ,length=10,unique = true)
    private String phonenumber;

    @Column(name="password",nullable = false ,length=100)
    private String password;

    @Column(name="date_of_birth",nullable = false ,length=100)
    private LocalDate dateofbirth;

    @Column(name="gender",nullable = false ,length=50)
    private String gender;

    @Column(name="is_admin")
    private boolean isAdmin;


    @OneToMany(mappedBy="userLogin",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Address>  addresses =new ArrayList<>();

    public Collection<? extends GrantedAuthority> getAuthorities() {
        String role= isAdmin ?"ROLE_ADMIN":"ROLE_STUDENT";
        return List.of(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public String getPassword()  {
        return this.password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return  true;
    }


}
