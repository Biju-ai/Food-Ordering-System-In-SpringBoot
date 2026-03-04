package com._sem.e_comm_for_5sem.dto.Responce;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MyCartResponce {
    private Long id;
    private int quantity;
    private double totalprice;

    private Long productid;
    private String productname;
    private double productprice;
    private String image;



}

