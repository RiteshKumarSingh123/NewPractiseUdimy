package com.example.Bank.controller;

import com.example.Bank.constants.AccountConstants;
import com.example.Bank.dto.CustomerWithDataDto;
import com.example.Bank.dto.ResponseDto;
import com.example.Bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
@Validated
public class AccountController {

    private AccountService service;

   @PostMapping("/saveCustomerDataWithDetails")
   public ResponseEntity<ResponseDto> saveCustomerDataWithDetails(@Valid @RequestBody CustomerWithDataDto customerWithDataDto){
       service.saveCustomerDataWithDetails(customerWithDataDto);
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(new ResponseDto(AccountConstants.status201,AccountConstants.message201));
   }

   @GetMapping("/getAccountDetails")
   public ResponseEntity<CustomerWithDataDto> getAccountDetails(@RequestParam String phoneNumber){
       CustomerWithDataDto customerWithDataDto = service.getAccountDetails(phoneNumber);
       return ResponseEntity.status(HttpStatus.OK)
               .body(customerWithDataDto);
   }

   @PutMapping("/updateCustomerDataWithdetails")
   public ResponseEntity<ResponseDto> updateCustomerDataWithDetails(@Valid @RequestBody CustomerWithDataDto customerWithDataDto){
       boolean updated = service.updateCustomerDataWithDetails(customerWithDataDto);
       if(updated) {
           return ResponseEntity.status(HttpStatus.OK)
                   .body(new ResponseDto(AccountConstants.status200, AccountConstants.message200));
       }else {
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                   .body(new ResponseDto(AccountConstants.status500,AccountConstants.message500));
       }
   }

   @DeleteMapping("deleteBankDetails")
   public ResponseEntity<ResponseDto>  deleteBankDetails(@RequestParam String phoneNumber){
       boolean deletedResponse = service.deleteBankDetails(phoneNumber);
       if(deletedResponse){
           return ResponseEntity.status(HttpStatus.OK)
                   .body(new ResponseDto(AccountConstants.status204,AccountConstants.message204));
       }else {
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                   .body(new ResponseDto(AccountConstants.status500,AccountConstants.message500));
       }
   }


}
