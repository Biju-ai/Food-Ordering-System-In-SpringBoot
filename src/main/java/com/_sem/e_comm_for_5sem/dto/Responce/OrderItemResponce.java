package com._sem.e_comm_for_5sem.dto.Responce;

import com._sem.e_comm_for_5sem.util.Enums.PaymentMethod;
import com._sem.e_comm_for_5sem.util.Enums.PaymentStatus;
import com._sem.e_comm_for_5sem.util.Enums.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemResponce {
    private Long id;
    private Double price;
    private int quantity;
    private String productName;
    private String productImage;
    private LocalDateTime time;
    private String tableNumber;
    private PaymentStatus paymentStatus;
    private Status status;
    private PaymentMethod paymentMethod;
    private String email;




}
