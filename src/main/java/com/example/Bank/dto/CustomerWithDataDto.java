package com.example.Bank.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CustomerWithDataDto {
    private String name;
    private String address;
    private String phoneNumber;
}
