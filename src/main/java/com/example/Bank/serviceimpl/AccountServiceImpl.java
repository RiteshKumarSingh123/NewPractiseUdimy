package com.example.Bank.serviceimpl;

import com.example.Bank.constants.AccountConstants;
import com.example.Bank.dto.CustomerWithDataDto;
import com.example.Bank.entity.Bank;
import com.example.Bank.entity.CustomerWithData;
import com.example.Bank.exception.CustomerAlreadyExistsException;
import com.example.Bank.mapper.CustomerWithDataMapper;
import com.example.Bank.repository.BankRepository;
import com.example.Bank.repository.CustomerWithDataRepository;
import com.example.Bank.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private  BankRepository bankRepository;

    private  CustomerWithDataRepository customerWithDataRepository;

    @Override
    public void saveCustomerDataWithDetails(CustomerWithDataDto customerWithDataDto){

        Optional<CustomerWithData> customerPhoneNumber = customerWithDataRepository.findByPhoneNumber(customerWithDataDto.getPhoneNumber());
        if(customerPhoneNumber.isPresent()){
            throw new CustomerAlreadyExistsException("CustomerAlready Exists with the given mobile number"+customerWithDataDto.getPhoneNumber());
        }
        CustomerWithData customerWithData = CustomerWithDataMapper.mapToCustomerWithData(customerWithDataDto,new CustomerWithData());
        customerWithData.setCreatedAt(LocalDateTime.now());
        customerWithData.setCreatedBy("Sun");
        CustomerWithData customerWithDataResponse = customerWithDataRepository.save(customerWithData);
        bankRepository.save(createCustomerAccount(customerWithDataResponse));

    }

    @Transactional
    public Bank createCustomerAccount(CustomerWithData customerWithDataResponse){
        Bank bankData = new Bank();
        System.out.println("i m comming");
        long accountId = System.currentTimeMillis();
        bankData.setAccountNumber(accountId);
        System.out.println("i m comming with accountId"+accountId);
        bankData.setName(customerWithDataResponse.getName());
        bankData.setAddress(AccountConstants.bankAddress);
        bankData.setCreatedAt(LocalDateTime.now());
        bankData.setCreatedBy(AccountConstants.bankName);
        return bankData;
    }

}
