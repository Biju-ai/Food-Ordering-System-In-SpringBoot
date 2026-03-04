package com._sem.e_comm_for_5sem.dto.Request;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemDto {
    private int quantity;
    private Long productid;

}
