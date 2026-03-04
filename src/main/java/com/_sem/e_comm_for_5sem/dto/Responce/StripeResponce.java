package com._sem.e_comm_for_5sem.dto.Responce;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.image.PixelGrabber;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class StripeResponce {
    private String status;
    private String message;
    private String sessionId;
    private String sessionUrl;


}
