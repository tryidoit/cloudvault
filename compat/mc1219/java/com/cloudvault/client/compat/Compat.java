package com.cloudvault.client.compat;

import com.cloudvault.client.HudLine;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import java.util.function.DoublePredicate;
import java.util.function.Supplier;

/** Every Minecraft/Fabric call whose shape changes between versions. One copy of this file per version family (see compat/ and versions.json). */
public final class Compat {
	private Compat() {}
	public static void setScreen(Minecraft mc, Screen s) { mc.setScreen(s); }
	public static Screen screen(Minecraft mc) { return mc.screen; }
	public static void leaveWorld(Minecraft mc) { mc.disconnect(new TitleScreen(), false); }
	public static void toast(Minecraft mc, String title, String message) {
		mc.getToastManager().addToast(new SystemToast(SystemToast.SystemToastId.NARRATOR_TOGGLE, Component.literal(title), Component.literal(message)));
	}
	public static String dimensionId(Level level) { return level.dimension().location().toString(); }
	public static KeyMapping registerOpenKey() {
		KeyMapping.Category cat = KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath("cloudvault", "main"));
		return KeyBindingHelper.registerKeyBinding(new KeyMapping("key.cloudvault.open", InputConstants.Type.KEYSYM, 66, cat));
	}
	public static void registerHud(Supplier<HudLine> source) {
		HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath("cloudvault", "world_indicator"), (g, dt) -> {
			HudLine l = source.get();
			if (l != null) g.drawString(Minecraft.getInstance().font, l.text(), 4, 4, l.color());
		});
	}
	public static LiteralArgumentBuilder<FabricClientCommandSource> literal(String name) { return ClientCommandManager.literal(name); }
	public static <T> RequiredArgumentBuilder<FabricClientCommandSource, T> argument(String name, ArgumentType<T> type) { return ClientCommandManager.argument(name, type); }
	public static void onScroll(Screen screen, DoublePredicate vertical) {
		ScreenMouseEvents.afterMouseScroll(screen).register((scr, mouseX, mouseY, horizontal, v, consumed) -> vertical.test(v));
	}
	public static void addWidget(Screen screen, AbstractWidget w) { Screens.getButtons(screen).add(w); }
}
