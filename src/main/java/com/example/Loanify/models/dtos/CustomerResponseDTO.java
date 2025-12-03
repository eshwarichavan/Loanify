package com.example.Loanify.models.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponseDTO {

    private Long id;
    private String userId;
    private String name;
    private String email;
    private Integer age;
    private Boolean isActive;
}
