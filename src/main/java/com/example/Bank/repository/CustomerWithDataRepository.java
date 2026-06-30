package com.example.Bank.repository;

import com.example.Bank.entity.CustomerWithData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerWithDataRepository extends JpaRepository<CustomerWithData,Long> {

  Optional<CustomerWithData> findByPhoneNumber(String phoneNumber);


}
