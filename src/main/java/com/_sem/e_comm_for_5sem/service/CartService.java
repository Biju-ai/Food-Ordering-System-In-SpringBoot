package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.dto.Request.CartDeletedByid;
import com._sem.e_comm_for_5sem.dto.Request.CartItemDto;
import com._sem.e_comm_for_5sem.dto.Responce.MyCartResponce;
import com._sem.e_comm_for_5sem.entity.*;
import com._sem.e_comm_for_5sem.repo.*;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final ProductRepository productRepository;

    private final UserRepository userRepository;


    private final CartRepository cartRepository;
    private final CartItemRespository cartItemRespository;
    private final AddressRepo addressRepo;

    public CartService(ProductRepository productRepository, UserRepository userRepository, CartRepository cartRepository, CartItemRespository cartItemRespository, AddressRepo addressRepo) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;

        this.cartRepository = cartRepository;
        this.cartItemRespository = cartItemRespository;
        this.addressRepo = addressRepo;
    }


    public ApiResponce<?> addtocart(CartItemDto cartItemDto, Principal principal) {
        try {
            UserLogin userLogin = userRepository.findByEmail(principal.getName());
            if (userLogin == null) {
                throw new RuntimeException("User not found with email");
            }


            Cart cart1 = cartRepository.findByUserLogin(userLogin);
            if (cart1==null) {
                Cart newCart = new Cart();
                newCart.setUserLogin(userLogin);
                cart1 = cartRepository.save(newCart);
            }

            Optional<Products> product= productRepository.findById(cartItemDto.getProductid());
            if(product== null){
                throw new EntityNotFoundException("Product not found");
            }
            Products products= product.get();

            List<CartItem> ExistItem= cartItemRespository.findByCartAndProduct(cart1,product);
            CartItem cartItem;
            if(!ExistItem.isEmpty()){

                cartItem=ExistItem.get(0);
                int newquantity=ExistItem.getFirst().getQuantity() + cartItemDto.getQuantity();
                cartItem.setQuantity(newquantity);
                cartItem.setTotalprice(product.get().getProductprice()*newquantity);
                cartItem.setTableNumber(ExistItem.get(0).getTableNumber());
                cartItemRespository.save(cartItem);
            }else {
               CartItem cartItem1=new CartItem();
                cartItem1.setCart(cart1);
                cartItem1.setProduct(products);
                cartItem1.setQuantity(cartItemDto.getQuantity());
                cartItem1.setProductimage(products.getProductimage());
                cartItem1.setProductname(products.getProductname());
                cartItem1.setTotalprice(products.getProductprice() * cartItemDto.getQuantity());

                cartItemRespository.save(cartItem1);
            }
            return RequestApi.success(1, "the idem is added successfully");

        } catch (Exception e) {
            return RequestApi.error(0, "fail to add to cart");
        }

    }

    public ApiResponce<?> mycart(Principal principal) {
        UserLogin userLogin = userRepository.findByEmail(principal.getName());
        if (userLogin == null) {
            return RequestApi.error(0, "User not found with email");
        }

        Cart cart = cartRepository.findByUserLogin(userLogin);
        if (cart == null) {
            return RequestApi.error(0, "cart not found");
        }

        List<CartItem> byCart = cartItemRespository.findByCart(cart);
        if (byCart.isEmpty()) {
            return RequestApi.error(0, "cart not found");
        }

        List<MyCartResponce> cartResponceList = byCart.stream().map(item -> {
            MyCartResponce myCartResponce = new MyCartResponce();
            myCartResponce.setId(item.getId());
            myCartResponce.setQuantity(item.getQuantity());
            myCartResponce.setTotalprice(item.getTotalprice());

            Products products = item.getProduct();
            myCartResponce.setProductid(products.getProductid());
            myCartResponce.setProductname(products.getProductname());
            myCartResponce.setProductprice(products.getProductprice());
            myCartResponce.setImage(products.getProductimage());

            return myCartResponce;
        }).toList();

        return RequestApi.success(1, "The items are", cartResponceList);
    }

    public ApiResponce<?> deleteByid(CartDeletedByid cartDeletedByid, Principal principal) {
        UserLogin userLogin = userRepository.findByEmail(principal.getName());
        if (userLogin == null) {
            return RequestApi.error(0, "User not found with email");
        }
        Cart cart = cartRepository.findByUserLogin(userLogin);
        if (cart == null) {
            return RequestApi.error(0, "cart not found");
        }

        Products products = productRepository.findById(cartDeletedByid.getProductid()).orElseThrow(() -> new EntityNotFoundException("product not found"));

        List<CartItem> cartItems = cartItemRespository.findByCartAndProduct(cart, Optional.ofNullable(products));
        if (cartItems.isEmpty()) {
            return RequestApi.error(0, "cartItem not found");
        }
        for (CartItem cartItem : cartItems) {
            cartItemRespository.deleteById(cartItem.getId());
        }
        return RequestApi.success(1, "the items are deleted successfully");
    }

    public ApiResponce<?> deleteAll(Principal principal) {
        UserLogin userLogin = userRepository.findByEmail(principal.getName());
        if (userLogin == null) {
            return RequestApi.error(0, "User not found with email");
        }
        Cart cart = cartRepository.findByUserLogin(userLogin);
        if (cart == null) {
            return RequestApi.error(0, "cart not found");
        }
        List<CartItem> cartItems = cartItemRespository.findByCart(cart);
        if (cartItems.isEmpty()) {
            return RequestApi.error(0, "cartItem not found");
        }
        for (CartItem cartItem : cartItems) {
            cartItemRespository.deleteById(cartItem.getId());
        }
        return RequestApi.success(1, "the items are deleted successfully");
    }



}
