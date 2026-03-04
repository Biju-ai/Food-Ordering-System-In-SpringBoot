package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Products,Long> {

    Optional<Products> findById(Long productid);
}
