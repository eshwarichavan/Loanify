package com.example.Loanify.models.dtos;

import com.example.Loanify.Validators.StrictEmailAddress;
import com.example.Loanify.Validators.ValidAge;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerCreateRequestDTO {


    @NotBlank(message = "Name is required")
    private String name;

    @StrictEmailAddress  //custom validation
    private String email;

    @NotBlank(message = "password is must be max 6 characters")
    private String password;

    @ValidAge  //custom validation
    private Integer age;

    @NotBlank(message = "gender is required")
    private String gender;

    @NotBlank(message = "city is required")
    private String city;

    private String country = "India";
}
