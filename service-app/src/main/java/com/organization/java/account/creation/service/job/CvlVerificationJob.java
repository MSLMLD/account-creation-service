package com.organization.java.account.creation.service.job;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.organization.java.account.creation.service.entity.AccountCreationData;
import com.organization.java.account.creation.service.entity.AccountAuditData;
import com.organization.java.account.creation.service.enums.RequestStatus;
import com.organization.java.account.creation.service.enums.AuditStatus;
import com.organization.java.account.creation.service.enums.Exchange;
import com.organization.java.account.creation.service.enums.SegmentName;
import com.organization.java.account.creation.service.repository.AccountCreationDataRepository;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Component
@Slf4j
public class CvlVerificationJob implements Job {

    @Autowired
    private AccountCreationDataRepository repository;

    private static final int MAX_ATTEMPTS = 5;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        log.info("Starting CVL Verification Job");
        
        List<AccountCreationData> pendingList = repository.findByStatus(RequestStatus.PENDING_CVL);
        int recordsToProcess = Math.min(pendingList.size(), 200);
        
        for(int i = 0; i < recordsToProcess; i++) {
            AccountCreationData data = pendingList.get(i);
            try {
                // Simulate gRPC call to CVL
                log.info("Calling CVL gRPC for profile: {}", data.getProfileId());
                
                // Add success audit
                AccountAuditData audit = AccountAuditData.builder()
                        .accountCreationData(data)
                        .exchange(Exchange.CVL)
                        .segmentName(SegmentName.EQ) // default mapping
                        .status(AuditStatus.SUCCESS)
                        .message("CVL Verification Successful")
                        .build();
                        
                data.getAuditLogs().add(audit);
                data.setStatus(RequestStatus.PENDING_CDSL);
                data.setAttemptCount(0);
                
                repository.save(data);
                
            } catch (Exception e) {
                log.error("CVL Verification failed for profile {}", data.getProfileId(), e);
                
                AccountAuditData audit = AccountAuditData.builder()
                        .accountCreationData(data)
                        .exchange(Exchange.CVL)
                        .segmentName(SegmentName.EQ)
                        .status(AuditStatus.FAILURE)
                        .message("Error: " + e.getMessage())
                        .build();
                
                data.getAuditLogs().add(audit);
                data.setAttemptCount(data.getAttemptCount() + 1);
                
                if (data.getAttemptCount() >= MAX_ATTEMPTS) {
                    data.setStatus(RequestStatus.REQUIRES_MANUAL_INTERVENTION);
                }
                
                repository.save(data);
            }
        }
        
        log.info("CVL Verification Job completed processing {} records", recordsToProcess);
    }
}
