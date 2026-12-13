package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;
import java.util.Objects;

/** Adapts delivery plans to the legacy owl-scroll notification API. */
public class OwlScrollNotificationAdapter implements NotificationChannel {
    private final LegacyOwlScroll legacyOwlScroll;

    public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
        this.legacyOwlScroll = Objects.requireNonNull(legacyOwlScroll, "legacy owl scroll must not be null");
    }

    @Override
    public String send(DeliveryPlan plan) {
        Objects.requireNonNull(plan, "plan must not be null");
        String recipient = plan.getRequest().getDestinationRealm().displayName();
        String inscription = plan.summary();
        return legacyOwlScroll.dispatchScroll(recipient, inscription);
    }
}
