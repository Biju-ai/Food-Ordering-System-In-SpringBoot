package com._sem.e_comm_for_5sem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="phone_number", nullable = false)
    private String phonenumber;

    @Column(name="table_number")
    private String tablenumber;


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="user_id",referencedColumnName ="id")
    @JsonIgnore // prevents infinite recursion
    private UserLogin userLogin;

}
