package edu.oop.guild.model;

import java.util.Objects;

import edu.oop.guild.creature.Creature;

// Result of planning delivery: who carries it, how it is sealed, and what it costs
public final class DeliveryPlan {
	private final DeliveryRequest request;
	private final Creature courier;
	private final String sealedLabel;
	private final int priceInCoins;

	public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins) {
		this.request = Objects.requireNonNull(request, "request must not be null");
		this.courier = Objects.requireNonNull(courier, "courier must not be null");
		this.sealedLabel = Objects.requireNonNull(sealedLabel, "sealedLabel must not be null");
		if (priceInCoins < 0) {
			throw new IllegalArgumentException("priceInCoins must not be negative");
		}
		this.priceInCoins = priceInCoins;
	}

	public DeliveryRequest getRequest() {
		return request;
	}

	public Creature getCourier() {
		return courier;
	}

	public String getSealedLabel() {
		return sealedLabel;
	}

	public int getPriceInCoins() {
		return priceInCoins;
	}

	public String summary() {
		return courier.name() + " delivers " + sealedLabel + " for " + priceInCoins + " coins";
	}
}