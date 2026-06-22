package com.example.Bank.controller;

import com.example.Bank.constants.AccountConstants;
import com.example.Bank.dto.CustomerWithDataDto;
import com.example.Bank.dto.ResponseDto;
import com.example.Bank.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
public class AccountController {

   private  AccountService service;

   @PostMapping("/saveCustomerDataWithDetails")
   public ResponseEntity<ResponseDto> saveCustomerDataWithDetails(@RequestBody CustomerWithDataDto customerWithDataDto){
       service.saveCustomerDataWithDetails(customerWithDataDto);
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(new ResponseDto(AccountConstants.status201,AccountConstants.message201));
   }

}
