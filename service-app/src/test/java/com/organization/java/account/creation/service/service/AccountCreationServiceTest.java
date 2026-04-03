package com.organization.java.account.creation.service.service;

import com.organization.java.account.creation.service.entity.AccountCreationData;
import com.organization.java.account.creation.service.enums.RequestStatus;
import com.organization.java.account.creation.service.repository.AccountCreationDataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AccountCreationServiceTest {

    @Mock
    private AccountCreationDataRepository repository;

    @InjectMocks
    private AccountCreationService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testInitiateAccountCreation_Success() {
        AccountCreationData mockData = new AccountCreationData();
        mockData.setId(100L);
        mockData.setProfileId("profile-123");
        mockData.setStatus(RequestStatus.PENDING_CVL);

        when(repository.save(any(AccountCreationData.class))).thenReturn(mockData);

        Long trackingId = service.initiateAccountCreation("profile-123");

        assertEquals(100L, trackingId);
        verify(repository, times(1)).save(argThat(data -> 
            data.getProfileId().equals("profile-123") && 
            data.getStatus() == RequestStatus.PENDING_CVL && 
            data.getAttemptCount() == 0
        ));
    }
}
