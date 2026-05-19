package com.example.midespensa.controllerdto;

public class RegisterDTO {
    private String userName;
    private String name;
    private String surname;
    private String password;

    public RegisterDTO() {}

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}