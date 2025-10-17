package com.FSD.Admin.dao;

import com.FSD.Admin.entity.Events;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminDao extends JpaRepository<Events, Long> {
    
}


// This class can be used to implement custom database operations if needed.
// Currently, it extends AdminRepository which provides basic CRUD operations.
// You can add custom methods here if required in the future.