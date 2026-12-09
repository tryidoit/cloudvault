package com.cloudvault.client.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The only place a screen's per-frame render method is overridden (its signature changes between versions). */
public abstract class RenderScreen extends Screen {
	protected RenderScreen(Component title) { super(title); }
	/** Called every frame after Minecraft drew the background and widgets. */
	protected abstract void drawAll(Gfx g, int mouseX, int mouseY);
	@Override
	public void extractRenderState(GuiGraphicsExtractor ge) {
		super.extractRenderState(ge);
		drawAll(new Gfx(ge), ge.mouseX(), ge.mouseY());
	}
}
