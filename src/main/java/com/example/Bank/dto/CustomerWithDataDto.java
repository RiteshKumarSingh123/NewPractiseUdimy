package com.example.Bank.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CustomerWithDataDto {
    @NotEmpty(message = "name cannot be empty or null")
    @Size(min = 5,max = 40,message = "name must be between 5 to 40 letters")
    private String name;

    @NotEmpty(message = "address cannot be empty or null")
    private String address;

    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Enter a valid 10-digit mobile number."
    )
    private String phoneNumber;
    private BankDto bankDto;
}
