package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.Service_for_pic.Image;
import com._sem.e_comm_for_5sem.dto.Request.ProductDeleteById;
import com._sem.e_comm_for_5sem.dto.Responce.ModifyProducts;
import com._sem.e_comm_for_5sem.dto.Responce.ProductResponse;
import com._sem.e_comm_for_5sem.entity.Products;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import com._sem.e_comm_for_5sem.repo.ProductRepository;
import com._sem.e_comm_for_5sem.repo.UserRepository;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductsService {

    private final ProductRepository productRepository;
    private final Image imageService;
    private final UserRepository userRepository;

    public ProductsService(ProductRepository productRepository, Image imageService, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.imageService = imageService;
        this.userRepository = userRepository;
    }

    public ApiResponce<?> insertProducts(ProductResponse productResponse){

            Products product = new Products();
            product.setProductname(productResponse.getProductname());
            product.setProductprice(productResponse.getProductprice());
            product.setProductimage(imageService.uploadImage(productResponse.getProductimage()));
            productRepository.save(product);
            return RequestApi.success(1, "Item is inserted successfully");
    }

    public ApiResponce<?> findAllProducts() throws IOException {
        List<Products> products = productRepository.findAll();
        if (products.isEmpty()) {
            return RequestApi.error(0, "Product list is empty");
        }
        return RequestApi.success(1, "Items found successfully", products);
    }


    public ApiResponce<?> deleteProductsById(ProductDeleteById productDeleteById) throws IOException {
        Long productid = productDeleteById.getProductid();

        Optional<Products> products = productRepository.findById(productid);
        if (products.isPresent()) {
        productRepository.deleteById(productDeleteById.getProductid());
        return RequestApi.success(1, "Items deleted successfully");
        }
       return RequestApi.error(0, "Product not found");
    }
    public ApiResponce<?> updateProductsById(ModifyProducts modifyProducts, Principal principal) throws IOException {
        UserLogin userLogin =userRepository.findByEmail(principal.getName());
        if (userLogin == null) {
            return RequestApi.error(0, "User not found");
        }
        Long productid = modifyProducts.getProductid();
        if(productid == null) {
            return RequestApi.error(0, "Productid not found");
        }
        Optional<Products> products = productRepository.findById(productid);
        if (products.isPresent()) {
            Products product = products.get();
            product.setProductname(modifyProducts.getProductname());
            product.setProductprice(modifyProducts.getProductprice());

            if(modifyProducts.getProductimage() != null && !modifyProducts.getProductimage().isEmpty()) {
                product.setProductimage(imageService.uploadImage(modifyProducts.getProductimage()));
            }
            productRepository.save(product);
            return RequestApi.success(1, "Items updated successfully");
        }
        return RequestApi.error(0, "Product not found");
    }
}