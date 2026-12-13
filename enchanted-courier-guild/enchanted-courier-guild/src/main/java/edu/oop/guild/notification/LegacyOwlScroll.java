package edu.oop.guild.notification;

/** Legacy owl-scroll notification API. */
public class LegacyOwlScroll {
    public String dispatchScroll(String recipient, String inscription) {
        if (recipient == null || recipient.isBlank() || inscription == null || inscription.isBlank()) {
            throw new IllegalArgumentException("Recipient and inscription must not be blank");
        }
        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}
