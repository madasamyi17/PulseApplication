package com.icanio.pulse.Model;

import com.icanio.pulse.Enums.EducationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_educations")
@Getter
@Setter
@NoArgsConstructor
public class UserEducation extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "education_type", nullable = false)
    private EducationType educationType;

    @Column(name = "institution_name", nullable = false)
    private String institutionName;

    @Column(name = "university")
    private String university;

    @Column(name = "degree")
    private String degree;

    @Column(name = "passing_year", nullable = false)
    private Integer passingYear;

    @Column(name = "marks")
    private Double marks;

    @Column(name = "percentage")
    private Double percentage;

    @Column(name = "cgpa")
    private Double cgpa;

    @Column(name = "certificate_path")
    private String certificatePath;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;
}