package com.example.Loanify.models.dtos;

import com.example.Loanify.Validators.StrictEmailAddress;
import com.example.Loanify.Validators.ValidAge;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerUpdateRequestDTO {


    @NotBlank(message = "Name is required")
    private String name;

    @StrictEmailAddress  //custom validation
    private String email;

    @NotBlank(message = "password is required")
    private String password;

    @ValidAge  //custom validation
    private Integer age;

    private String gender;

    private String city;

    private Boolean isActive;
}
