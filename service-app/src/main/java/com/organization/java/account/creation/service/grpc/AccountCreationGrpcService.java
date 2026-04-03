package com.organization.java.account.creation.service.grpc;

import com.organization.java.account.creation.service.grpc.AccountCreationServiceGrpc;
import com.organization.java.account.creation.service.grpc.InitiateAccountCreationRequest;
import com.organization.java.account.creation.service.grpc.InitiateAccountCreationResponse;
import com.organization.java.account.creation.service.service.AccountCreationService;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.service.GrpcService;
import org.springframework.stereotype.Service;

@Service
@GrpcService
@RequiredArgsConstructor
@Slf4j
public class AccountCreationGrpcService extends AccountCreationServiceGrpc.AccountCreationServiceImplBase {

    private final AccountCreationService accountCreationService;

    @Override
    public void initiateAccountCreation(InitiateAccountCreationRequest request, StreamObserver<InitiateAccountCreationResponse> responseObserver) {
        log.info("Received gRPC request to initiate account creation for profile: {}", request.getProfileId());
        
        try {
            Long trackingId = accountCreationService.initiateAccountCreation(request.getProfileId());
            
            InitiateAccountCreationResponse response = InitiateAccountCreationResponse.newBuilder()
                    .setAccepted(true)
                    .setMessage("Account creation initiated successfully")
                    .setTrackingId(String.valueOf(trackingId))
                    .build();
            
            responseObserver.onNext(response);
            responseObserver.onCompleted();
            
        } catch (Exception e) {
            log.error("Error initiating account creation: {}", e.getMessage());
            responseObserver.onError(Status.INTERNAL
                    .withDescription("Internal server error: " + e.getMessage())
                    .asRuntimeException());
        }
    }
}
