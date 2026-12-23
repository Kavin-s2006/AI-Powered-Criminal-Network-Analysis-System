package com.crimenet.casework;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CaseRepository extends JpaRepository<CaseRecord,Long> {
    long countByStatus(String status);
}
