package com._sem.e_comm_for_5sem.entity;

import com._sem.e_comm_for_5sem.util.Enums.PaymentMethod;
import com._sem.e_comm_for_5sem.util.Enums.PaymentStatus;
import com._sem.e_comm_for_5sem.util.Enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cart_item")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int quantity;
    private double totalprice;
    private String productimage;
    private String productname;
    private String tableNumber;
    private String phoneNumber;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",nullable = false)
    private Products product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id",nullable = false)
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="address")
    private Address address;

}
