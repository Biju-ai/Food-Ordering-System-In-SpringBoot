package com._sem.e_comm_for_5sem.dto.Responce;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class ProductResponse {
    private String productname;
    private int productprice;
    private MultipartFile productimage;
}
