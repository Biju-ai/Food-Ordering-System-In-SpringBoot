package com._sem.e_comm_for_5sem.controller;

import com._sem.e_comm_for_5sem.dto.Request.CartDeletedByid;
import com._sem.e_comm_for_5sem.dto.Request.CartItemDto;
import com._sem.e_comm_for_5sem.service.CartService;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;


@RestController
@RequestMapping("/api/user")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/addtocart")
    public ApiResponce<?> addtocart(@RequestBody CartItemDto cartItemDto, Principal principal){
        return cartService.addtocart(cartItemDto, principal);
    }

    @PostMapping("/mycart")
    public ApiResponce<?> findall(Principal principal){
        return cartService.mycart(principal);
    }


    @PostMapping("/deleteByid")
    public ApiResponce<?> deletecartbyid(@RequestBody CartDeletedByid cartdeletedByid, Principal principal){
        return cartService.deleteByid(cartdeletedByid, principal);
    }

    @PostMapping("/deleteAll")
    public ApiResponce<?> deleteall(Principal principal){
        return cartService.deleteAll(principal);
    }
}
