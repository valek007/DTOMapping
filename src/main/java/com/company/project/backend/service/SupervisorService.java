package com.company.project.backend.service;

import com.company.project.backend.dto.SupervisorDTO;
import java.util.List;

public interface SupervisorService {
    SupervisorDTO findById(Long id);
    List<SupervisorDTO> findAll();
    void save(SupervisorDTO supervisorDTO);
    void update(SupervisorDTO supervisorDTO);
    void delete(Long id);
}
