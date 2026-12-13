package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

/** Strategy interface for calculating delivery prices. */
public interface DeliveryCostStrategy {
    int estimateCoins(DeliveryRequest request);
}
