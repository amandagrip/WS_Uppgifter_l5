package com.amanda.WS_Uppgifter_l5.model;

public record CustomUser(
        int id,
        String username,
        String password,
        boolean isEnabled){
}
