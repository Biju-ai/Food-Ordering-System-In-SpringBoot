package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Orders,Long> {


    List<Orders> findByPaymentintentId(String paymentintentId);

}
