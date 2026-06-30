package com.example.Bank.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BankDto {

    @NotEmpty(message = "address cannot to empty or null")
    private String address;

    @NotEmpty(message = "accountNumber cannot be empty or null")
    @Pattern(
            regexp = "^\\d{10}$",
            message = "Account number must contain exactly 10 numeric digits."
    )
    private long accountNumber;

    @NotEmpty(message = "name cannot to empty or null")
    @Size(min = 5,max = 40,message = "name should be between 5 to 40 letters")
    private String name;
}
