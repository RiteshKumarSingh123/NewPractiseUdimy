package com.example.Bank.service;

import com.example.Bank.dto.CustomerWithDataDto;


public interface AccountService {

 public void saveCustomerDataWithDetails(CustomerWithDataDto customerWithDataDto);

 public CustomerWithDataDto getAccountDetails(String phoneNumber);

 public boolean updateCustomerDataWithDetails(CustomerWithDataDto customerWithDataDto);

 public boolean deleteBankDetails(String phoneNumber);

}
