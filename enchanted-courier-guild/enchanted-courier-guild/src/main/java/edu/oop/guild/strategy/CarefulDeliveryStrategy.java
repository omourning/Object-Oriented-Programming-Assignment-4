package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;
import java.util.Objects;

/** Pricing policy for deliveries requiring careful handling. */
public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int packageFee;
        PackageType type = request.getPackageType();
        switch (type) {
            case FOOD -> packageFee = 20;
            case POTION -> packageFee = 25;
            case ARTIFACT -> packageFee = 37;
            default -> throw new IllegalStateException("Unsupported package type: " + type);
        }
        return 2 * request.getWeightKg() + 2 * request.getDistanceLeagues() + packageFee;
    }
}
