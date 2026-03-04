package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.Cart;
import com._sem.e_comm_for_5sem.entity.CartItem;
import com._sem.e_comm_for_5sem.entity.Products;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRespository extends JpaRepository<CartItem,Long> {

    List<CartItem> findByCart(Cart cart);
    List<CartItem> findByCartAndProduct(Cart cart1, Optional<Products> product);
}
