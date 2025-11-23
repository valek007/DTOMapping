package com.company.project.backend.mapper;

import com.company.project.backend.dto.SupervisorDTO;
import com.company.project.backend.entity.Supervisor;

public class SupervisorMapper {

    public static SupervisorDTO toDTO(Supervisor s) {
        if (s == null) return null;
        return SupervisorDTO.builder()
                .id(s.getId())
                .name(s.getName())
                .title(s.getTitle())
                .salary(s.getSalary())
                .hire_date(s.getHire_date())
                .subordinantes(s.getSubordinantes())
                .build();
    }

    public static Supervisor toEntity(SupervisorDTO dto) {
        if (dto == null) return null;
        return Supervisor.builder()
                .id(dto.getId())
                .name(dto.getName())
                .title(dto.getTitle())
                .salary(dto.getSalary())
                .hire_date(dto.getHire_date())
                .subordinantes(dto.getSubordinantes())
                .build();
    }
}
