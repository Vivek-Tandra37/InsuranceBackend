package com.vivekt.insurance.plan.service.impl;


import java.util.List;

import org.springframework.stereotype.Service;

import com.vivekt.insurance.plan.entity.InsurancePlan;
import com.vivekt.insurance.plan.repository.InsurancePlanRepository;
import com.vivekt.insurance.plan.service.InsurancePlanService;

@Service
public class InsurancePlanServiceImpl
        implements InsurancePlanService {

    private final InsurancePlanRepository repository;

    public InsurancePlanServiceImpl(
            InsurancePlanRepository repository) {
        this.repository = repository;
    }

    @Override
    public InsurancePlan save(InsurancePlan plan) {
        return repository.save(plan);
    }

    @Override
    public List<InsurancePlan> getAll() {
        return repository.findAll();
    }

    @Override
    public InsurancePlan getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public InsurancePlan update(
            Long id,
            InsurancePlan plan) {

        InsurancePlan existing =
                repository.findById(id).orElse(null);

        existing.setPlanName(plan.getPlanName());
        existing.setPlanType(plan.getPlanType());
        existing.setCoverageAmount(
                plan.getCoverageAmount());
        existing.setMonthlyPremium(
                plan.getMonthlyPremium());
        existing.setStatus(plan.getStatus());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
