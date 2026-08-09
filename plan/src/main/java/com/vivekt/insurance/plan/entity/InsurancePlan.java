package com.vivekt.insurance.plan.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "insurance_plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsurancePlan {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long planId;

	@NotBlank
	private String planName;

	@NotBlank
	private String planType;

	private Double coverageAmount;

	private Double monthlyPremium;

	private String status;
}
