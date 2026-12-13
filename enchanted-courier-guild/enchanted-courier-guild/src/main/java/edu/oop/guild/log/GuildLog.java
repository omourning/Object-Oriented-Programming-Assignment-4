package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

// Singleton: one shared record of guild delivery activity
public final class GuildLog {
	private static final GuildLog INSTANCE = new GuildLog();

	private final List<String> entries = new ArrayList<>();

	private GuildLog() {
	}

	public static GuildLog getInstance() {
		return INSTANCE;
	}

	public synchronized void record(String entry) {
		entries.add(Objects.requireNonNull(entry, "entry must not be null"));
	}

//	Returns read-only snapshot so callers can't change log behind its back
	public synchronized List<String> entries() {
		return Collections.unmodifiableList(new ArrayList<>(entries));
	}

	public synchronized int size() {
		return entries.size();
	}

	public synchronized void clear() {
		entries.clear();
	}
}