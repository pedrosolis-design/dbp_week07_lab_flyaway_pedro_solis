package com.week_lab07_01.auth.dto;

public class UserInfoDto {
    private String username;

    public UserInfoDto(String username){
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}