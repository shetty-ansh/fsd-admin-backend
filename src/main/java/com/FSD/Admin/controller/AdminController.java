package com.FSD.Admin.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.FSD.Admin.entity.Events;
import com.FSD.Admin.service.AdminService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class AdminController {
    
    @Autowired
    private AdminService AdminService;


    @PostMapping("/save/Events")
    public Events saveEvent(@RequestBody Events events) {
        return AdminService.saveEvent(events);
    }

    @GetMapping("/get/Events")
    public List<Events> getEvent() {
        return AdminService.getEvent();
    }

    @GetMapping("/get/Events/{id}")
    public void getEventbyId(@PathVariable Long id) {
        AdminService.getEventbyId(id);
    }

    @DeleteMapping("/delete/Events/{id}")
    public void deleteEventbyId(@PathVariable Long id) {
        AdminService.deleteEventbyId(id);
    }

    @PutMapping("/update/Events")
    public void updateEvent(@RequestBody Events events){
        AdminService.updateEvent(events);
    }
    
    // Test endpoint to verify the application is running
    @GetMapping("/test")
    public String testEndpoint() {
    return "Test Success!"; 
}
}

