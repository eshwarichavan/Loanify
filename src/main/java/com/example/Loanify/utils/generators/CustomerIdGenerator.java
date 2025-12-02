package com.example.Loanify.utils.generators;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CustomerIdGenerator {

    // for user id generator :
    public static String generate(){
        return "CUST-" + UUID.randomUUID().toString()
                .substring(0,8)
                .toUpperCase();
    }
}
