package com.aq.jaqmod;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.aq.jaqmod.LootTable.LootTableModifier;
import com.aq.jaqmod.item.AQPie;


public class AQDMod implements ModInitializer {
	public static final String MOD_ID = "aqd_mod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		AQPie.RegisterModItems();

		LootTableModifier.ModifyLootTables();

	

		

		LOGGER.info("AQMOD RAN SUCCESSFULLY!");
		

		
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
