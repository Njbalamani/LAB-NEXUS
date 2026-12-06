package com.labnexus.repository;

import com.labnexus.entity.TestResult;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    List<TestResult> findByExperimentId(Long experimentId);
}
