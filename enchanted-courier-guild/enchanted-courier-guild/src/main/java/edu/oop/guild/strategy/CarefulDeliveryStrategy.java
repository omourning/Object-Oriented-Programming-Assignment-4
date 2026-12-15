package edu.oop.guild.strategy;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

// Pricing policy for deliveries requiring careful handling
public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
	private final Map<PackageType, Integer> packageFees = new EnumMap<>(PackageType.class);

	public CarefulDeliveryStrategy() {
		packageFees.put(PackageType.FOOD, 20);
		packageFees.put(PackageType.POTION, 25);
		packageFees.put(PackageType.ARTIFACT, 37);
	}

	@Override
	public int estimateCoins(DeliveryRequest request) {
		Objects.requireNonNull(request, "request must not be null");
		return 2 * request.getWeightKg() + 2 * request.getDistanceLeagues() + packageFees.get(request.getPackageType());
	}
}