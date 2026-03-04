package com._sem.e_comm_for_5sem.dto.Responce;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class UserList {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private String phonenumber;
    @JsonFormat(pattern = "yyyy-M-d")
    private LocalDate dateofbirth;
    private String gender;

}
