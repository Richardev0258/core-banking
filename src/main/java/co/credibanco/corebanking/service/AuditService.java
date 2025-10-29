package co.credibanco.corebanking.service;

import co.credibanco.corebanking.entity.AuditLog;
import co.credibanco.corebanking.repository.AuditLogRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository repo;

    public AuditService(AuditLogRepository repo) {
        this.repo = repo;
    }

    public void record(String entity, String entityId, String operation, String payload, String username) {
        AuditLog al = new AuditLog();
        al.setTimestamp(LocalDateTime.now());
        al.setEntityName(entity);
        al.setEntityId(entityId);
        al.setOperation(operation);
        al.setPayload(payload);
        al.setUsername(username == null ? "system" : username);
        repo.save(al);
    }
}
