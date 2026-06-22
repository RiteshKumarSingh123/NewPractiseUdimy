package com.example.Bank.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ResponseDto {
    private String statusCode;
    private String statusMessage;
}
