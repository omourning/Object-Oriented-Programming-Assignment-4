package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

// Abstract Factory: creates matching family of courier and seal for one realm

public interface RealmFactory {
	Creature createCourier();

	PackageSeal createSeal();
}