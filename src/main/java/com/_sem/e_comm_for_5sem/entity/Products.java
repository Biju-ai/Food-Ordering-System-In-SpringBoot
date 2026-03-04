package com._sem.e_comm_for_5sem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Entity
@Getter
@Setter
@Table(name = "products")
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productid;

    @Column(name = "product_name", nullable = false, length = 100)  // Note: fixed column name
    private String productname;

    @Column(name = "product_price", nullable = false)
    private int productprice;

    @Column(name="product_image")
    private String productimage;







}