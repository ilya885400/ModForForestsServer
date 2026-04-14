package com.example;

import eu.pb4.polymer.core.api.item.PolymerItemUtils;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Nottooexpensive2611 implements DedicatedServerModInitializer {
	public static final String MOD_ID = "nottooexpensive2611";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static Item SMETANA;

	@Override
	public void onInitializeServer() {
		// 1. Создаем ResourceKey для предмета (это новый стандарт 26.1.1)
		net.minecraft.resources.ResourceKey<Item> smetanaKey = net.minecraft.resources.ResourceKey.create(
				BuiltInRegistries.ITEM.key(),
				Identifier.fromNamespaceAndPath(MOD_ID, "smetana")
		);
		SMETANA = Registry.register(
				BuiltInRegistries.ITEM,
				smetanaKey,
				new Smetana(new Item.Properties().setId(smetanaKey))
		);
		PolymerResourcePackUtils.addModAssets(MOD_ID);
// Добавьте эту строку, если используете Polymer Core
	//PolymerItemUtils.registerPolymerItem(SMETANA);

	}
}