package com.organization.java.account.creation.service.grpc;

import com.organization.java.account.creation.service.service.AccountCreationService;
import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AccountCreationGrpcServiceTest {

    @Mock
    private AccountCreationService accountCreationService;

    @Mock
    private StreamObserver<InitiateAccountCreationResponse> responseObserver;

    @InjectMocks
    private AccountCreationGrpcService grpcService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testInitiateAccountCreation_Success() {
        InitiateAccountCreationRequest request = InitiateAccountCreationRequest.newBuilder()
                .setProfileId("profile-999")
                .build();

        when(accountCreationService.initiateAccountCreation("profile-999")).thenReturn(12345L);

        grpcService.initiateAccountCreation(request, responseObserver);

        ArgumentCaptor<InitiateAccountCreationResponse> responseCaptor = ArgumentCaptor.forClass(InitiateAccountCreationResponse.class);
        verify(responseObserver, times(1)).onNext(responseCaptor.capture());
        verify(responseObserver, times(1)).onCompleted();
        verify(responseObserver, never()).onError(any());

        InitiateAccountCreationResponse response = responseCaptor.getValue();
        assertTrue(response.getAccepted());
        assertEquals("Account creation initiated successfully", response.getMessage());
        assertEquals("12345", response.getTrackingId());
    }

    @Test
    void testInitiateAccountCreation_Error() {
        InitiateAccountCreationRequest request = InitiateAccountCreationRequest.newBuilder()
                .setProfileId("profile-error")
                .build();

        when(accountCreationService.initiateAccountCreation("profile-error"))
                .thenThrow(new IllegalArgumentException("Invalid profile data"));

        grpcService.initiateAccountCreation(request, responseObserver);

        verify(responseObserver, never()).onNext(any());
        verify(responseObserver, never()).onCompleted();
        verify(responseObserver, times(1)).onError(any(io.grpc.StatusRuntimeException.class));
    }
}
