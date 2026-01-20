package edu.icet.aop;

import edu.icet.model.entity.AuditLogs;
import edu.icet.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Aspect
@Component
@RequiredArgsConstructor

public class AuditShadow {

    private final AuditLogRepository auditLogRepository;

    @AfterThrowing(
            pointcut = "@annotation(edu.icet.annotation.AuditFailure)",
            throwing = "ex")
    public void logBookingFailure(Exception ex) {
        AuditLogs log = new AuditLogs();
        log.setAuditLogId(UUID.randomUUID().toString());
        log.setAction("BOOKING_FAILURE");
        log.setTimestamp(LocalDateTime.now());
        log.setDetails(ex.getMessage());
        log.setUserId("SYSTEM_LOG");

        auditLogRepository.save(log);
    }
}