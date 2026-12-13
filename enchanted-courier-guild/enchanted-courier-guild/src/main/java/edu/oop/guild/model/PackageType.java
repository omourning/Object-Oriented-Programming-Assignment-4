package edu.oop.guild.model;

// Kinds of packages guild accepts, each with customer-facing label
public enum PackageType {
	FOOD(label: "Snackcrate"),
	POTION(label: "Potion case"),
	ARTIFACT(label: "Ancient artifact");
	
	private final String label;
	
	PackageType(String label) {
		this.label = label;
	}
	
	public String label() {
		return label;
	}
}