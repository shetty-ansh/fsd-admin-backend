package com.FSD.Admin.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.FSD.Admin.dao.AdminDao;
import com.FSD.Admin.entity.Events;

@Service
public class AdminService {

    @Autowired
    private AdminDao admindao;

    public Events saveEvent(Events events){
        return admindao.save(events);
    }

    public List<Events> getEvent() {
        List<Events> events = new ArrayList<>();
        admindao.findAll().forEach(events::add);
        return events;
    }

    public Events getEventbyId(Long id) {
        return admindao.findById(id).orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    public void deleteEventbyId(Long id){
        admindao.deleteById(id);
    }

    public Events updateEvent(Events events){
        admindao.findById(events.getId()).orElseThrow();
        return admindao.save(events);
    }
}
