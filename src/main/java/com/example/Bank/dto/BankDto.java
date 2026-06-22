package com.example.Bank.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BankDto {
    private String address;
    private long accountNumber;
    private String name;
}
