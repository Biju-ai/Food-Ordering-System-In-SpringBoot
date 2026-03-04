package com._sem.e_comm_for_5sem.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="comment_section")

public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="tabel_number")
    private int tableNumber;

    @Column(name="comment")
    private String comment;

    @Column(name="posted_at")
    private LocalDateTime postedAt;

    @Column(name="user_email")
    private String userEmail;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="user_login_email",referencedColumnName = "id")
    @JsonIgnore
    private UserLogin userLogin;
}
