package com.example.Loanify.utils.generators;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EMIGenerator {

    public static String generate(){
        return "EMI-" + UUID.randomUUID().toString()
                .substring(0,8)
                .toUpperCase();
    }
}
