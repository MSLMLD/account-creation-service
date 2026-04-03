package com.organization.java.account.creation.service.job;

import com.organization.java.account.creation.service.entity.AccountCreationData;
import com.organization.java.account.creation.service.enums.RequestStatus;
import com.organization.java.account.creation.service.repository.AccountCreationDataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ExchangeVerificationJobTest {

    @Mock
    private AccountCreationDataRepository repository;

    @Mock
    private JobExecutionContext context;

    @InjectMocks
    private ExchangeVerificationJob job;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testExecute_Success() throws JobExecutionException {
        AccountCreationData data = new AccountCreationData();
        data.setId(1L);
        data.setProfileId("profile-xyz");
        data.setStatus(RequestStatus.PENDING_EXCHANGE);
        data.setAttemptCount(0);
        data.setAuditLogs(new ArrayList<>());

        when(repository.findByStatus(RequestStatus.PENDING_EXCHANGE)).thenReturn(Collections.singletonList(data));

        job.execute(context);

        assertEquals(RequestStatus.COMPLETED, data.getStatus());
        verify(repository, times(1)).save(data);
    }
}
