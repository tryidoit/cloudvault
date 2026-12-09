package com.terraformersmc.modmenu.api;

/** Compile-only stand-in for Mod Menu's API (same names and signatures); excluded from the jar so the real Mod Menu is used at runtime. */
public interface ModMenuApi {
	default ConfigScreenFactory<?> getModConfigScreenFactory() { return screen -> null; }
}
