package com._sem.e_comm_for_5sem.repo;

import com._sem.e_comm_for_5sem.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepo extends JpaRepository<Address,Long> {

}
