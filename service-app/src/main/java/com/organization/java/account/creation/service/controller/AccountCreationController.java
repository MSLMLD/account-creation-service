package com.organization.java.account.creation.service.controller;

import com.organization.java.account.creation.service.entity.AccountAuditData;
import com.organization.java.account.creation.service.entity.AccountCreationData;
import com.organization.java.account.creation.service.enums.Exchange;
import com.organization.java.account.creation.service.enums.RequestStatus;
import com.organization.java.account.creation.service.repository.AccountCreationDataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.Optional;

@RestController
@RequestMapping("/api/account-creation")
@RequiredArgsConstructor
@Slf4j
public class AccountCreationController {
    
    private final AccountCreationDataRepository repository;

    /**
     * Resets the status from REQUIRES_MANUAL_INTERVENTION to the appropriate pending stage 
     * based on the last recorded audit. This allows the background cron jobs to pick up 
     * the request again.
     */
    @PostMapping("/reset/{profileId}")
    public ResponseEntity<?> resetManualIntervention(@PathVariable String profileId) {
        log.info("REST request to reset manual intervention for profile: {}", profileId);
        
        Optional<AccountCreationData> dataOpt = repository.findByProfileId(profileId);
        if (dataOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        AccountCreationData data = dataOpt.get();
        if (data.getStatus() != RequestStatus.REQUIRES_MANUAL_INTERVENTION) {
            return ResponseEntity.badRequest()
                    .body("Only requests with status REQUIRES_MANUAL_INTERVENTION can be reset.");
        }
        
        // Determine recovery state from audit logs
        RequestStatus resetStatus = RequestStatus.PENDING_CVL; // default fallback
        
        Optional<AccountAuditData> lastAudit = data.getAuditLogs().stream()
                .sorted(Comparator.comparing(AccountAuditData::getCreatedAt).reversed())
                .findFirst();
                
        if (lastAudit.isPresent()) {
            Exchange lastExchange = lastAudit.get().getExchange();
            switch (lastExchange) {
                case CVL:
                    resetStatus = RequestStatus.PENDING_CVL;
                    break;
                case CDSL:
                    resetStatus = RequestStatus.PENDING_CDSL;
                    break;
                case NSE:
                case BSE:
                    resetStatus = RequestStatus.PENDING_EXCHANGE;
                    break;
                default:
                    resetStatus = RequestStatus.PENDING_CVL;
            }
        }
        
        log.info("Resetting status for profile {} from {} to {}", 
                 profileId, data.getStatus(), resetStatus);
                 
        data.setStatus(resetStatus);
        data.setAttemptCount(0); // Reset attempt count so cron picks it up again
        repository.save(data);
        
        return ResponseEntity.ok("Status reset to " + resetStatus);
    }
}
