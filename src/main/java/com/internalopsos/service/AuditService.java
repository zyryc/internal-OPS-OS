package com.internalopsos.service;

import com.internalopsos.entity.AuditLog;
import com.internalopsos.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public void log(String entity, Long entityId, String action, String actor, String payload) {
        AuditLog log = new AuditLog();
        log.setEntityName(entity);
        log.setEntityId(entityId);
        log.setAction(action);
        log.setActor(actor);
        log.setPayload(payload);
        auditLogRepository.save(log);
    }
}
