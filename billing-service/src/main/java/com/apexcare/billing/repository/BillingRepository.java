package com.apexcare.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.apexcare.billing.entity.Billing;

public interface BillingRepository extends JpaRepository<Billing, Long> {
}