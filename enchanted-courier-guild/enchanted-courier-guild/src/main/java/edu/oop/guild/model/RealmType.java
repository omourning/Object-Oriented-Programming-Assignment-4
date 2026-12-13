package edu.oop.guild.model;

// Fantasy realms guild delivers to, each with display name
public enum RealmType {
	SKY(displayName: "Sky Kingdom"),
	UNDERGROUND(displayName: "Underground Market");
	
	private final String displayName;
	
	RealmType(String displayName) {
		this.displayName = displayName;
	}
	
	public String displayName() {
		return displayName;
	}
}