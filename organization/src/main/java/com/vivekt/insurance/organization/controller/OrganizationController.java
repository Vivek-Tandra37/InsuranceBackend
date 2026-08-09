package com.vivekt.insurance.organization.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vivekt.insurance.organization.entity.Organization;
import com.vivekt.insurance.organization.service.OrganizationService;

@RestController
@RequestMapping("/organizations")
public class OrganizationController {

	private final OrganizationService service;

	public OrganizationController(OrganizationService service) {
		this.service = service;
	}

	@PostMapping
	public Organization createOrganization(@RequestBody Organization organization) {

		return service.saveOrganization(organization);
	}

	@GetMapping
	public List<Organization> getOrganizations() {

		return service.getAllOrganizations();
	}

	@GetMapping("/{id}")
	public Organization getOrganization(@PathVariable Long id) {

		return service.getOrganizationById(id);
	}
			
	@PutMapping("/{id}")
	public Organization updateOrganization(@PathVariable Long id, @RequestBody Organization organization) {

		return service.updateOrganization(id, organization);
	}

	@DeleteMapping("/{id}")
	public void deleteOrganization(@PathVariable Long id) {

		service.deleteOrganization(id);
	}
}
