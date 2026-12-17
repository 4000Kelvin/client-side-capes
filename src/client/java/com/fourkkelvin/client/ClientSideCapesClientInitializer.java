package com.fourkkelvin.client;

import com.ibm.icu.impl.data.ResourceReader;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;


public class ClientSideCapesClientInitializer implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		PackRepository packRepository = Minecraft.getInstance().getResourcePackRepository();
		Path configPath = FabricLoader.getInstance().getConfigDir().resolve( "client-side-capes.json");

		// Place cape scanning inside a Resource Loader listener. Allows us to easily scan capes whenever is reasonable (world load, texture reload)
		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(
				Identifier.fromNamespaceAndPath("client-side-capes", "cape_texture_scanner"),
				(ResourceManagerReloadListener) resourceManager -> {
					CustomCapeRegistry.scanAndRegisterCapes();
				}
		);

		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
			client.execute(() -> {
				/*
				// Scan Resource Pack folder on world load. If pack found and not active, activate
				System.out.println("[Client-Side-Capes] Scanning Resource Pack Folder...");
				boolean isPackInstalled = packRepository.getPack("file/Custom Capes.zip") != null;
				boolean isPackActive = packRepository.getSelectedIds().contains("file/Custom Capes.zip");

				if (isPackInstalled) {
					if (isPackActive) {
						System.out.println("[Client-Side-Capes] Custom Capes Resource Pack Installed and Active");
					} else {
						List<String> selectedPacks = new ArrayList<>(packRepository.getSelectedIds());
						selectedPacks.add("file/Custom Capes.zip"); // inserting as highest priority
						packRepository.setSelected(selectedPacks);

						// Save to options and actually load textures
						Minecraft.getInstance().options.updateResourcePacks(packRepository);
						Minecraft.getInstance().reloadResourcePacks();
						System.out.println("[Client-Side-Capes] Successfully Activated Custom Capes Resource Pack");
					}
					// Now that Resource Pack is active, check and update config file

				} else {
					System.out.println("[Client-Side-Capes] Custom Capes Resource Pack not found! Cannot load Cape Data.");
				}
				 */
				System.out.println("[Client-Side-Capes] World loaded. Initiating custom cape asset stream...");
				assert client.player != null;
				System.out.println(client.player.getStringUUID());


				packRepository.reload(); // Safety check rescan resourcepacks
				CustomCapeRegistry.scanAndRegisterCapes();
				//ToggleCommand.register();
            });

		});

	}

}