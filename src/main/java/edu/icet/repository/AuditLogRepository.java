package edu.icet.repository;

import edu.icet.model.entity.AuditLogs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLogs,String> {
}
