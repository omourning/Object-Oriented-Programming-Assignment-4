package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.strategy.DeliveryCostStrategy;
import java.util.Objects;

/** Coordinates courier selection, package sealing, pricing, and logging. */
public class DeliveryPlanner {
    private final RealmFactory realmFactory;
    private final DeliveryCostStrategy costStrategy;
    private final GuildLog guildLog;

    public DeliveryPlanner(RealmFactory realmFactory, DeliveryCostStrategy costStrategy, GuildLog guildLog) {
        this.realmFactory = Objects.requireNonNull(realmFactory, "realm factory must not be null");
        this.costStrategy = Objects.requireNonNull(costStrategy, "cost strategy must not be null");
        this.guildLog = Objects.requireNonNull(guildLog, "guild log must not be null");
    }

    public DeliveryPlan plan(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        Creature courier = realmFactory.createCourier();
        if (!courier.canCarry(request)) {
            throw new IllegalStateException("Courier cannot carry this delivery request");
        }
        String label = request.getPackageType().label() + " to "
                + request.getDestinationRealm().displayName();
        String sealedLabel = realmFactory.createSeal().apply(label);
        int price = costStrategy.estimateCoins(request);
        DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, price);
        guildLog.record(plan.summary());
        return plan;
    }
}
