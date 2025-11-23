package com.company.project.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@SqlResultSetMapping(
        name = "NameTitleMapping",
        classes = @ConstructorResult(
                targetClass = NameTitle.class,
                columns = {
                        @ColumnResult(name = "id", type = Long.class),
                        @ColumnResult(name = "name")
                }
        )
)
@Table(name = "supervisors", schema = "company")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supervisor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String title;
    private Double salary;

    @Temporal(TemporalType.DATE)
    private Date hire_date;
    private Integer subordinantes;
}
