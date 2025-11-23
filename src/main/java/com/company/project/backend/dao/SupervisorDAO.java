package com.company.project.backend.dao;

import com.company.project.backend.entity.Supervisor;

import java.util.List;

public interface SupervisorDAO {
    Supervisor findById(Long id);
    List<Supervisor> findAll();
    void save(Supervisor supervisor);
    void update(Supervisor supervisor);
    void delete(Supervisor supervisor);
}
