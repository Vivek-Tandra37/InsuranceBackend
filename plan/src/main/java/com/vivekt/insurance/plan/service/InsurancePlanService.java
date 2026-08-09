package com.vivekt.insurance.plan.service;

import java.util.List;

import com.vivekt.insurance.plan.entity.InsurancePlan;

public interface InsurancePlanService {

	InsurancePlan save(InsurancePlan plan);

	List<InsurancePlan> getAll();

	InsurancePlan getById(Long id);

	InsurancePlan update(Long id, InsurancePlan plan);

	void delete(Long id);
}
