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
public interface CartRepository extends JpaRepository<Cart,Long> {

   Cart findByUserLogin(UserLogin user);
   Optional<Cart> findById(Long id);

}
