package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;
import java.util.Objects;

/** Pricing policy for expedited deliveries. */
public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int packageFee;
        switch (request.getPackageType()) {
            case FOOD -> packageFee = 3;
            case POTION -> packageFee = 18;
            case ARTIFACT -> packageFee = 12;
            default -> throw new IllegalStateException("Unsupported package type: " + request.getPackageType());
        }
        int cost = 3 * request.getWeightKg() + 5 * request.getDistanceLeagues() + packageFee;
        return cost + (request.isFragile() ? 10 : 0);
    }
}
