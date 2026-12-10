package com.nisovin.magicspells.util.recipes;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerRecipeDiscoverEvent;

public class RecipeDiscoverListener implements Listener {

	private static final ScopedValue<Void> SHOW_NOTIFICATION = ScopedValue.newInstance();

	@EventHandler
	private void onDiscover(PlayerRecipeDiscoverEvent event) {
		if (!SHOW_NOTIFICATION.isBound()) return;
		event.shouldShowNotification(false);
	}

	public static void suppressNotificationWhile(Runnable op) {
		ScopedValue.where(SHOW_NOTIFICATION, null).run(op);
	}

}
