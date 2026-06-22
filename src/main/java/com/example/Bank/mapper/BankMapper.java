package com.example.Bank.mapper;

import com.example.Bank.dto.BankDto;
import com.example.Bank.entity.Bank;
import org.springframework.stereotype.Component;

@Component
public class BankMapper {

    public static BankDto mapToBankDto(Bank bank,BankDto bankDto){
        bankDto.setName(bank.getName());
        bankDto.setAddress(bank.getAddress());
        bankDto.setAccountNumber(bank.getAccountNumber());
        return bankDto;
    }

    public static Bank mapToBank(BankDto bankDto,Bank bank){
        bank.setAddress(bankDto.getAddress());
        bank.setName(bankDto.getName());
        bank.setAccountNumber(bankDto.getAccountNumber());
        return bank;
    }
}
