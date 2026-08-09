package com.vivekt.insurance.plan.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vivekt.insurance.plan.entity.InsurancePlan;
import com.vivekt.insurance.plan.service.InsurancePlanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/plans")
public class InsurancePlanController {

	private final InsurancePlanService service;

	public InsurancePlanController(InsurancePlanService service) {

		this.service = service;
	}

	@PostMapping
	public InsurancePlan createPlan(@Valid @RequestBody InsurancePlan plan) {

		return service.save(plan);
	}

	@GetMapping
	public List<InsurancePlan> getAllPlans() {

		return service.getAll();
	}

	@GetMapping("/{id}")
	public InsurancePlan getPlanById(@PathVariable Long id) {

		return service.getById(id);
	}

	@PutMapping("/{id}")
	public InsurancePlan updatePlan(@PathVariable Long id, @RequestBody InsurancePlan plan) {

		return service.update(id, plan);
	}

	@DeleteMapping("/{id}")
	public String deletePlan(@PathVariable Long id) {

		service.delete(id);
		return "Plan deleted successfully";
	}
}
