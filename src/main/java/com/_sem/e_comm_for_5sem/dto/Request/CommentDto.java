package com._sem.e_comm_for_5sem.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CommentDto {
    private int tableNumber;
    private String comment;
    @JsonFormat(pattern ="yy-mm-dd hh-mm-ss")
    private LocalDateTime postedAt;
    private String email;

}
