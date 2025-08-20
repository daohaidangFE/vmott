package com.dangdh.fresher_management.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class FresherProjectId implements Serializable {

    @Column(name = "fresher_id")
    private Integer fresherId;

    @Column(name = "project_id")
    private Integer projectId;
}

