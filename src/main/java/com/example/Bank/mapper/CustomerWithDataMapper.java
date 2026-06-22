package com.example.Bank.mapper;

import com.example.Bank.dto.CustomerWithDataDto;
import com.example.Bank.entity.CustomerWithData;
import org.springframework.stereotype.Component;

@Component
public class CustomerWithDataMapper {

    public static CustomerWithDataDto mapToCustomerWithDataDto(CustomerWithData customerWithData,CustomerWithDataDto customerWithDataDto){
        customerWithDataDto.setAddress(customerWithData.getAddress());
        customerWithDataDto.setName(customerWithData.getName());
        customerWithDataDto.setPhoneNumber(customerWithData.getPhoneNumber());
        return customerWithDataDto;
    }

    public static CustomerWithData mapToCustomerWithData(CustomerWithDataDto customerWithDataDto,CustomerWithData customerWithData){
        customerWithData.setAddress(customerWithDataDto.getAddress());
        customerWithData.setName(customerWithDataDto.getName());
        customerWithData.setPhoneNumber(customerWithDataDto.getPhoneNumber());
        return customerWithData;
    }
}
