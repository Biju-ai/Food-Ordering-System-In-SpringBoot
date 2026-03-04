package com._sem.e_comm_for_5sem.controller;

import com._sem.e_comm_for_5sem.dto.Request.ProductDeleteById;
import com._sem.e_comm_for_5sem.dto.Responce.ModifyProducts;
import com._sem.e_comm_for_5sem.dto.Responce.ProductResponse;
import com._sem.e_comm_for_5sem.entity.Products;
import com._sem.e_comm_for_5sem.service.ProductsService;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

@RestController
@RequestMapping("/api/products")
public class productController {

    private final ProductsService productsService;

    public productController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @PostMapping("/insertProducts")
    public ApiResponce<?> insertProducts(@ModelAttribute ProductResponse productResponse){
        return productsService.insertProducts(productResponse);
    }



    @GetMapping("/findAll/product")
    public ApiResponce<?>findAll() throws IOException {
       return productsService.findAllProducts();
    }

    @PostMapping("/deleteProductById")
    public ApiResponce<?> deleteProductById(@RequestBody ProductDeleteById productDeleteById) throws IOException {
        return productsService.deleteProductsById(productDeleteById);
    }
    @PostMapping("/modify/ProductId")
    public ApiResponce<?> modifyrProductId(@ModelAttribute ModifyProducts modifyProducts, Principal principal) throws IOException {
        return productsService.updateProductsById(modifyProducts,principal);
    }


}