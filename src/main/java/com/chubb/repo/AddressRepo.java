package com.chubb.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chubb.request.Address;
import com.chubb.request.Order;

public interface AddressRepo extends JpaRepository<Address,String> {

}
