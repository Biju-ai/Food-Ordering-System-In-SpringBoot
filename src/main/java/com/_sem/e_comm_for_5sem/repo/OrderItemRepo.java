package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.OrdersItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepo extends JpaRepository<OrdersItems,Long> {

}
