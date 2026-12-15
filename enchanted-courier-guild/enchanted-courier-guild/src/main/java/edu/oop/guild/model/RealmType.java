package edu.oop.guild.model;

// Fantasy realms guild delivers to, each with display name
public enum RealmType {
	SKY("Sky Kingdom"), UNDERGROUND("Underground Market");

	private final String displayName;

	RealmType(String displayName) {
		this.displayName = displayName;
	}

	public String displayName() {
		return displayName;
	}
}