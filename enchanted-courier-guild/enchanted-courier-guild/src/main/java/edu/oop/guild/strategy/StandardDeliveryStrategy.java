package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import java.util.Objects;

/** Pricing policy for ordinary deliveries. */
public class StandardDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int cost = 2 * request.getWeightKg() + 3 * request.getDistanceLeagues() + 3;
        return cost + (request.isFragile() ? 5 : 0);
    }
}
