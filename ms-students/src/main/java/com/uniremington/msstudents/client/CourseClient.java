package com.uniremington.msstudents.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "MS-COURSES")
public interface CourseClient {

    @PutMapping("/courses/{id}/reserve")
    void reserveSlot(@PathVariable("id") Long id);

    @PutMapping("/courses/{id}/release")
    void releaseSlot(@PathVariable("id") Long id);
}