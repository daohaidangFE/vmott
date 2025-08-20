package com.dangdh.fresher_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "fresher_projects")
public class FresherProject {

    @EmbeddedId
    private FresherProjectId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("fresherId")
    @JoinColumn(name = "fresher_id")
    private Fresher fresher;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("projectId")
    @JoinColumn(name = "project_id")
    private Project project;

    @Column(name = "join_date", nullable = false)
    private LocalDate joinDate;
}
