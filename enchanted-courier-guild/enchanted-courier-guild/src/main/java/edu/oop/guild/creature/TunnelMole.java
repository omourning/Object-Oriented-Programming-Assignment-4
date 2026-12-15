package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

// Underground-realm courier: small but knows every tunnel.

public class TunnelMole extends Creature {
	public TunnelMole() {
		super("Grumble the Tunnel Mole", 30, RealmType.UNDERGROUND);
	}
}