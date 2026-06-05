package com.uniremington.msstudents.dto;

public class StudentDTO {

    private String fullName;

    private boolean active;

    public StudentDTO() {
    }

    public StudentDTO(String fullName, boolean active) {
        this.fullName = fullName;
        this.active = active;
    }

    public String getFullName() {
        return fullName;
    }

    public boolean isActive() {
        return active;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}