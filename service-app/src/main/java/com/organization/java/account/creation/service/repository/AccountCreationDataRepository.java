package com.organization.java.account.creation.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organization.java.account.creation.service.entity.AccountCreationData;
import com.organization.java.account.creation.service.enums.RequestStatus;

import java.time.LocalDateTime;
import java.util.List;

import java.util.Optional;

@Repository
public interface AccountCreationDataRepository extends JpaRepository<AccountCreationData, Long> {
    
    Optional<AccountCreationData> findByProfileId(String profileId);
    
    List<AccountCreationData> findByStatus(RequestStatus status);
    
    // For finding stuck requests (e.g. timeout logic)
    List<AccountCreationData> findByStatusAndUpdatedAtBefore(RequestStatus status, LocalDateTime before);
}
