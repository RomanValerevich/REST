package ru.netology.rest.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserInput {
    @NotBlank
    @Size(min = 3, max = 15)
    private String user;
    @NotBlank
    @Size(min = 4, message = "Password must be at least 4 characters long")
    private String password;


    public UserInput(String user, String password) {
        this.user = user;
        this.password = password;
    }

    public UserInput() {
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
