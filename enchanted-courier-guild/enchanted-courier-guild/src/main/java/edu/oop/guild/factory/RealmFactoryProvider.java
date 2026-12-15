package edu.oop.guild.factory;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

import edu.oop.guild.model.RealmType;

// Chooses concrete realm factory for destination realm
// Adding realm means registering one more factory here

public class RealmFactoryProvider {
	private final Map<RealmType, Supplier<RealmFactory>> factories = new EnumMap<>(RealmType.class);

	public RealmFactoryProvider() {
		factories.put(RealmType.SKY, SkyRealmFactory::new);
		factories.put(RealmType.UNDERGROUND, UndergroundRealmFactory::new);
	}

	public RealmFactory forRealm(RealmType realmType) {
		Objects.requireNonNull(realmType, "realmType must not be null");
		return factories.get(realmType).get();
	}
}