package com.organization.java.account.creation.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organization.java.account.creation.service.entity.AccountAuditData;

@Repository
public interface AccountAuditDataRepository extends JpaRepository<AccountAuditData, Long> {

}
