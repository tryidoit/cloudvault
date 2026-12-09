package com.cloudvault.client.compat;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Thin wrapper over Minecraft's GUI drawing object, which is renamed/reshaped between versions. */
public final class Gfx {
	private final GuiGraphicsExtractor g;
	public Gfx(GuiGraphicsExtractor g) { this.g = g; }
	public void text(Font font, String s, int x, int y, int color, boolean shadow) { g.text(font, s, x, y, color, shadow); }
}
