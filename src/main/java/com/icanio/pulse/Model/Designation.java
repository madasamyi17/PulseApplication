package com.icanio.pulse.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "designations",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"department_id", "name"}
                )
        }
)
public class Designation extends BaseEntity {
    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "department_id",
            nullable=false
    )
    private Department department;
}
