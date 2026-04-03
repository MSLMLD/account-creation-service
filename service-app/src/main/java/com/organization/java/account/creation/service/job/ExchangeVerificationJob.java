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
public class ExchangeVerificationJob implements Job {

    @Autowired
    private AccountCreationDataRepository repository;

    private static final int MAX_ATTEMPTS = 5;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        log.info("Starting Exchange Verification Job");
        
        List<AccountCreationData> pendingList = repository.findByStatus(RequestStatus.PENDING_EXCHANGE);
        int recordsToProcess = Math.min(pendingList.size(), 200);
        
        for(int i = 0; i < recordsToProcess; i++) {
            AccountCreationData data = pendingList.get(i);
            try {
                // Simulate gRPC call to NSE (representing all segments & exchanges)
                log.info("Calling NSE gRPC (batch config) for profile: {}", data.getProfileId());
                
                // Add success audit for NSE
                AccountAuditData audit = AccountAuditData.builder()
                        .accountCreationData(data)
                        .exchange(Exchange.NSE)
                        .segmentName(SegmentName.EQ) // Assume batch maps logically across segments
                        .status(AuditStatus.SUCCESS)
                        .message("Exchange Verification Successful")
                        .build();
                        
                data.getAuditLogs().add(audit);
                
                // Sync calls to OMS, Profile, and Notification service
                callOmsIntegration(data.getProfileId());
                callProfileIntegration(data.getProfileId());
                callNotificationIntegration(data.getProfileId());
                
                data.setStatus(RequestStatus.COMPLETED);
                data.setAttemptCount(0);
                
                repository.save(data);
                
            } catch (Exception e) {
                log.error("Exchange Verification failed for profile {}", data.getProfileId(), e);
                
                AccountAuditData audit = AccountAuditData.builder()
                        .accountCreationData(data)
                        .exchange(Exchange.NSE)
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
        
        log.info("Exchange Verification Job completed processing {} records", recordsToProcess);
    }
    
    private void callOmsIntegration(String profileId) throws Exception {
        log.info("Simulating synchronous OMS gRPC call for profile: {}", profileId);
        // Throw exception on failure
    }
    
    private void callProfileIntegration(String profileId) throws Exception {
        log.info("Simulating synchronous Profile gRPC call for profile: {}", profileId);
        // Throw exception on failure
    }
    
    private void callNotificationIntegration(String profileId) throws Exception {
        log.info("Simulating synchronous Notification gRPC call for profile (Email & Popup): {}", profileId);
        // Throw exception on failure
    }
}
