package com.vivekt.insurance.organization.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vivekt.insurance.organization.entity.Organization;
import com.vivekt.insurance.organization.repository.OrganizationRepository;
import com.vivekt.insurance.organization.service.OrganizationService;

@Service
public class OrganizationServiceImpl implements OrganizationService {

	private final OrganizationRepository repository;

	public OrganizationServiceImpl(OrganizationRepository repository) {
		this.repository = repository;
	}

	@Override
	public Organization saveOrganization(Organization organization) {
		return repository.save(organization);
	}

	@Override
	public List<Organization> getAllOrganizations() {
		return repository.findAll();
	}

	@Override
	public Organization getOrganizationById(Long id) {
		return repository.findById(id).orElse(null);
	}

	@Override
	public Organization updateOrganization(Long id, Organization organization) {

		Organization existing = repository.findById(id).orElse(null);

		existing.setOrganizationName(organization.getOrganizationName());

		existing.setOrganizationCode(organization.getOrganizationCode());

		existing.setStatus(organization.getStatus());

		return repository.save(existing);
	}

	@Override
	public void deleteOrganization(Long id) {
		repository.deleteById(id);
	}
}
