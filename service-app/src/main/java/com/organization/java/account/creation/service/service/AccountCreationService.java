package com.organization.java.account.creation.service.service;

import com.organization.java.account.creation.service.entity.AccountCreationData;
import com.organization.java.account.creation.service.enums.RequestStatus;
import com.organization.java.account.creation.service.repository.AccountCreationDataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountCreationService {
    
    private final AccountCreationDataRepository accountCreationDataRepository;
    
    @Transactional
    public Long initiateAccountCreation(String profileId) {
        log.info("Initiating account creation pipeline for profile: {}", profileId);
        
        AccountCreationData data = AccountCreationData.builder()
                .profileId(profileId)
                .status(RequestStatus.PENDING_CVL)
                .attemptCount(0)
                .build();
        
        data = accountCreationDataRepository.save(data);
        return data.getId();
    }
}
