package com.example.Bank.serviceimpl;

import com.example.Bank.constants.AccountConstants;
import com.example.Bank.dto.BankDto;
import com.example.Bank.dto.CustomerWithDataDto;
import com.example.Bank.entity.Bank;
import com.example.Bank.entity.CustomerWithData;
import com.example.Bank.exception.CustomerAlreadyExistsException;
import com.example.Bank.exception.ResourceNotFoundException;
import com.example.Bank.mapper.BankMapper;
import com.example.Bank.mapper.CustomerWithDataMapper;
import com.example.Bank.repository.BankRepository;
import com.example.Bank.repository.CustomerWithDataRepository;
import com.example.Bank.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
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
        CustomerWithData customerWithDataResponse = customerWithDataRepository.save(customerWithData);
        bankRepository.save(createCustomerAccount(customerWithDataResponse));

    }

    @Transactional
    public Bank createCustomerAccount(CustomerWithData customerWithDataResponse){
        Bank bankData = new Bank();
        long accountId = System.currentTimeMillis();
        bankData.setAccountNumber(accountId);
        bankData.setName(customerWithDataResponse.getName());
        bankData.setAddress(AccountConstants.bankAddress);
        return bankData;
    }


    @Override
    public CustomerWithDataDto getAccountDetails(String phoneNumber){
        CustomerWithData customerWithData = customerWithDataRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(()-> new ResourceNotFoundException("customer","phoneNumber",phoneNumber));
        Bank bank = bankRepository.findById(customerWithData.getCustomerId())
                .orElseThrow(()-> new ResourceNotFoundException("Bank","customerId",String.valueOf(customerWithData.getCustomerId())));
        CustomerWithDataDto customerWithDataDto = CustomerWithDataMapper.mapToCustomerWithDataDto(customerWithData,new CustomerWithDataDto());
        customerWithDataDto.setBankDto(BankMapper.mapToBankDto(bank,new BankDto()));
        return customerWithDataDto;
    }

    @Override
    public boolean updateCustomerDataWithDetails(CustomerWithDataDto customerWithDataDto){
        boolean updatedData = false;
        BankDto bankDto = customerWithDataDto.getBankDto();
        if(bankDto != null) {
            Bank bank = bankRepository.findByAccountNumber(bankDto.getAccountNumber())
                    .orElseThrow(()-> new ResourceNotFoundException("Bank","accountNumber",String.valueOf(bankDto.getAccountNumber())));
           BankMapper.mapToBank(bankDto,bank);
           bank = bankRepository.save(bank);
           long customerId = bank.getId();
           CustomerWithData customerWithData = customerWithDataRepository.findById(customerId)
                   .orElseThrow(()-> new ResourceNotFoundException("CustomerWithData","customerId",String.valueOf(customerId)));
           CustomerWithDataMapper.mapToCustomerWithData(customerWithDataDto,customerWithData);
           customerWithDataRepository.save(customerWithData);
         updatedData = true;
        }
        return updatedData;
    }

    @Override
    public boolean deleteBankDetails(String phoneNumber){
        boolean deletedData = false;
        CustomerWithData customerWithData = customerWithDataRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(()-> new ResourceNotFoundException("CustomerWithData","phoneNumber",String.valueOf(phoneNumber)));
        if(customerWithData != null) {
            customerWithDataRepository.deleteById(customerWithData.getCustomerId());
            bankRepository.deleteById(customerWithData.getCustomerId());
            deletedData = true;
        }
        return deletedData;
    }

}
