package edu.oop.guild.seal;

// magical seal that wraps package label and has durability rating

public interface PackageSeal {
	String apply(String label);

	int durability();
}