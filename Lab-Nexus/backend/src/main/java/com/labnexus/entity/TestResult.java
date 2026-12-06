package com.labnexus.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "test_results")
public class TestResult extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "experiment_id", nullable = false)
    private Experiment experiment;

    @Column(nullable = false)
    private String parameterName;

    private String measuredValue;

    private String unit;

    private String acceptableRange;

    @Column(nullable = false)
    private boolean outOfRange = false;

    private boolean verified = false;

    private boolean approved = false;

    @Column(length = 2000)
    private String notes;
}
