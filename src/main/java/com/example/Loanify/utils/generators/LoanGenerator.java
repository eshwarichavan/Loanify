package com.example.Loanify.utils.generators;

import com.fasterxml.jackson.databind.annotation.JsonTypeResolver;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class LoanGenerator {

    public static String generate(){
        return "LOAN-" + UUID.randomUUID().toString()
                .substring(0,8)
                .toUpperCase();
    }
}
