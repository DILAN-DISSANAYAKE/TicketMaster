package edu.icet.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class AuditLogs {
    @Id
    private String auditLogId;
    private String action;
    private String userId;
    private String details;
    private LocalDateTime timestamp;
}
