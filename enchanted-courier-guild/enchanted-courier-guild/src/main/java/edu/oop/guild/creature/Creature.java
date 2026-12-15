package edu.oop.guild.creature;

import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

// Base type for every courier creature. Subclasses supply their identity;
// shared carrying rule lives here so it is written only once.
public abstract class Creature {
	private final String name;
	private final int carryingCapacityKg;
	private final RealmType nativeRealm;

	protected Creature(String name, int carryingCapacityKg, RealmType nativeRealm) {
		this.name = name;
		this.carryingCapacityKg = carryingCapacityKg;
		this.nativeRealm = nativeRealm;
	}

	public String name() {
		return name;
	}

	public int carryingCapacityKg() {
		return carryingCapacityKg;
	}

	public RealmType nativeRealm() {
		return nativeRealm;
	}

	/**
	 * A creature can carry a request only inside its own realm and within its
	 * weight limit.
	 */
	public boolean canCarry(DeliveryRequest request) {
		Objects.requireNonNull(request, "request must not be null");
		return request.getDestinationRealm() == nativeRealm && request.getWeightKg() <= carryingCapacityKg;
	}
}