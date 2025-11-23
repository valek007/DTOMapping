package com.company.project.backend.dto;

import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupervisorDTO {
    private Long id;
    private String name;
    private String title;
    private Double salary;
    private Date hire_date;
    private Integer subordinantes;
}
