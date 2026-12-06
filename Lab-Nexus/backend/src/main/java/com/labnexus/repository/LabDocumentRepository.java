package com.labnexus.repository;

import com.labnexus.entity.LabDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabDocumentRepository extends JpaRepository<LabDocument, Long> {
}
