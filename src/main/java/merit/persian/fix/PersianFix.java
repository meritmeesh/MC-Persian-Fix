package merit.persian.fix;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import merit.persian.fix.PersianShaper;

public class PersianFix implements ModInitializer {
	public static final String MOD_ID = "persian_fix";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// LOGGER.info(PersianShaper.shape("پدر"));
		// LOGGER.info(PersianShaper.shape("چتر"));
		// LOGGER.info(PersianShaper.shape("ژاله"));
		// LOGGER.info(PersianShaper.shape("کودک"));
		// LOGGER.info(PersianShaper.shape("گلاب"));
		// LOGGER.info(PersianShaper.shape("کیبورد"));
		// LOGGER.info(PersianShaper.shape("می‌روم"));

	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
