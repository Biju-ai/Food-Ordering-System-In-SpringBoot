package com._sem.e_comm_for_5sem.entity;

import com._sem.e_comm_for_5sem.util.Enums.PaymentMethod;
import com._sem.e_comm_for_5sem.util.Enums.PaymentStatus;
import com._sem.e_comm_for_5sem.util.Enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="order_item")
public class OrdersItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double price;
    private int quantity;
    private String productName;
    private String productImage;
    private LocalDateTime time;
    private String tableNumber;
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
    @Enumerated(EnumType.STRING)
    private Status status;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    private String phoneNumber;
    private String email;

    @ManyToOne
    @JoinColumn(name="order_id")
    private Orders orders;


    @ManyToOne
    @JoinColumn(name="product_id")
    private Products products;



}
