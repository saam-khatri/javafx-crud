package com.saam.desktop.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

import java.time.LocalDate;

public class User {
    private final SimpleBooleanProperty status = new SimpleBooleanProperty();

    private int id;
    private String name;
    private String email;
    private String password;
    private String role;
    private String address;
    private LocalDate dob;
    private String image;

    public User(){}
    public User(int id, String name, String email, String password, String role, String address, LocalDate dob, String image, boolean status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.address = address;
        this.dob = dob;
        this.image = image;
        this.status.set(status);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }


    public boolean isStatus() {
        return status.get();
    }
    public void setStatus(boolean status) {
        this.status.set(status);
    }
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public BooleanProperty statusProperty() {
        return status;
    }




}
