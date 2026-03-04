package com._sem.e_comm_for_5sem.dto.Request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class OrderRequest {
    private List<Long> orderid;
    private Long addresid;
    private String tabelNumber;
}
