package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

/** Modern interface for sending delivery notifications. */
public interface NotificationChannel {
    String send(DeliveryPlan plan);
}
