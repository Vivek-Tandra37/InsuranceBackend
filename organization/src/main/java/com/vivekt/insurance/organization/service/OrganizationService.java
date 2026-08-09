package com.vivekt.insurance.organization.service;

import java.util.List;

import com.vivekt.insurance.organization.entity.Organization;

public interface OrganizationService {

	Organization saveOrganization(Organization organization);

	List<Organization> getAllOrganizations();

	Organization getOrganizationById(Long id);

	Organization updateOrganization(Long id, Organization organization);

	void deleteOrganization(Long id);
}
