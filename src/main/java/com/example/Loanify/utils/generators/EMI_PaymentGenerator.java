package com.example.Loanify.utils.generators;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EMI_PaymentGenerator {

    public static String generate(){
        return "PAY-" + UUID.randomUUID().toString()
                .substring(0,8)
                .toUpperCase();
    }
}
