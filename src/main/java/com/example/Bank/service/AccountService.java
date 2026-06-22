package com.example.Bank.service;

import com.example.Bank.dto.CustomerWithDataDto;
import org.springframework.stereotype.Service;



public interface AccountService {

 public void saveCustomerDataWithDetails(CustomerWithDataDto customerWithDataDto);
}
