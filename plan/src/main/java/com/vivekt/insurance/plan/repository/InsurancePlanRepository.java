package com.vivekt.insurance.plan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vivekt.insurance.plan.entity.InsurancePlan;

public interface InsurancePlanRepository extends JpaRepository<InsurancePlan, Long> {

}
