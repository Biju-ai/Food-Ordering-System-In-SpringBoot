package com._sem.e_comm_for_5sem.dto.Responce;

import jakarta.persistence.GeneratedValue;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class ModifyProducts {
    private Long productid;
    private String productname;
    private int productprice;
    private MultipartFile productimage;
}
