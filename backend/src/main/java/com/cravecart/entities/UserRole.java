package com.cravecart.entities;

import jakarta.persistence.EnumeratedValue;

public enum UserRole {
	CUSTOMER("customer"), OWNER("owner"), DELIVERY_PARTNER("delivery_partner");

	@EnumeratedValue
	private final String databaseValue;

	UserRole(String databaseValue) {
		this.databaseValue = databaseValue;
	}
}