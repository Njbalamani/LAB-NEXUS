package com.labnexus.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "samples")
public class Sample extends BaseEntity {
    @Column(nullable = false, unique = true)
    private String sampleCode;

    @Column(nullable = false)
    private String sampleType;

    private String priority;

    private String conditionNote;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SampleStatus status = SampleStatus.REGISTERED;

    private LocalDate collectionDate;

    private LocalDate receivedDate;

    private String storageLocation;

    private String barcodeValue;

    private String qrValue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "laboratory_id", nullable = false)
    private Laboratory laboratory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registered_by_id")
    private UserAccount registeredBy;
}
