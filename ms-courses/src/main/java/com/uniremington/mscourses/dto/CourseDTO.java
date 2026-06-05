package com.uniremington.mscourses.dto;

public class CourseDTO {

    private String name;
    private Integer availableSlots;

    public CourseDTO() {
    }

    public CourseDTO(String name, Integer availableSlots) {
        this.name = name;
        this.availableSlots = availableSlots;
    }

    public String getName() {
        return name;
    }

    public Integer getAvailableSlots() {
        return availableSlots;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAvailableSlots(Integer availableSlots) {
        this.availableSlots = availableSlots;
    }
}