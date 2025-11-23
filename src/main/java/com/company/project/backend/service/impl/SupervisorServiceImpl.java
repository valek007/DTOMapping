package com.company.project.backend.service.impl;

import com.company.project.backend.dao.SupervisorDAO;
import com.company.project.backend.dto.SupervisorDTO;
import com.company.project.backend.entity.Supervisor;
import com.company.project.backend.mapper.SupervisorMapper;
import com.company.project.backend.service.SupervisorService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class SupervisorServiceImpl implements SupervisorService {

    private final SupervisorDAO supervisorDAO;

    @Override
    public SupervisorDTO findById(Long id) {
        Supervisor supervisor = supervisorDAO.findById(id);
        return SupervisorMapper.toDTO(supervisor);
    }

    @Override
    public List<SupervisorDTO> findAll() {
        return supervisorDAO.findAll().stream()
                .map(SupervisorMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void save(SupervisorDTO supervisorDTO) {
        Supervisor supervisor = SupervisorMapper.toEntity(supervisorDTO);
        supervisorDAO.save(supervisor);
    }

    @Override
    public void update(SupervisorDTO supervisorDTO) {
        Supervisor supervisor = SupervisorMapper.toEntity(supervisorDTO);
        supervisorDAO.update(supervisor);
    }

    @Override
    public void delete(Long id) {
        Supervisor supervisor = supervisorDAO.findById(id);
        supervisorDAO.delete(supervisor);
    }
}
