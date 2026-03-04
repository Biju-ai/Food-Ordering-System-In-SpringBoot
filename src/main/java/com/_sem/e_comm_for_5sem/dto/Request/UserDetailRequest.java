package com._sem.e_comm_for_5sem.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UserDetailRequest {
    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private String phonenumber;

    @JsonFormat(pattern = "yyyy-M-d")
    private LocalDate dateofbirth;
    private String gender;



}
