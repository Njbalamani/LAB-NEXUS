package com.labnexus.repository;

import com.labnexus.entity.QualityRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QualityRecordRepository extends JpaRepository<QualityRecord, Long> {
}
