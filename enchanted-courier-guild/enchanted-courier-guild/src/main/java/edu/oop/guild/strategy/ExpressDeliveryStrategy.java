package edu.oop.guild.strategy;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

// Pricing policy for expedited deliveries
public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
	private final Map<PackageType, Integer> packageFees = new EnumMap<>(PackageType.class);

	public ExpressDeliveryStrategy() {
		packageFees.put(PackageType.FOOD, 3);
		packageFees.put(PackageType.POTION, 18);
		packageFees.put(PackageType.ARTIFACT, 12);
	}

	@Override
	public int estimateCoins(DeliveryRequest request) {
		Objects.requireNonNull(request, "request must not be null");
		int cost = 3 * request.getWeightKg() + 5 * request.getDistanceLeagues()
				+ packageFees.get(request.getPackageType());
		return cost + (request.isFragile() ? 10 : 0);
	}
}