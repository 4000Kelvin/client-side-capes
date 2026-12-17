package com.fourkkelvin.client;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.core.ClientAsset;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;

import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class CustomCapeRegistry {

    // Hashmaps are basically a python dictionary
    public static final Map<UUID, ClientAsset.ResourceTexture> UUID_CAPE_MAP = new HashMap<>();

    public static void scanAndRegisterCapes() {

        Pack capePack = Minecraft.getInstance().getResourcePackRepository().getPack("file/Custom Capes.zip");

        System.out.println("[ClientSideCapes] Scanning Custom Capes Pack for Textures");

        List<String> capeFilenames = new ArrayList<>();

        if (capePack == null) {
            System.out.println("[ClientSideCapes] Cape pack not found!");
            return;
        }

        try (Stream<PackResources> packResourcesStream = capePack.open()) {
            packResourcesStream.forEach(packResources -> {
                System.out.println("[ClientSideCapes] Opened Pack");
                packResources.listResources(PackType.CLIENT_RESOURCES, "client-side-capes", "textures", (location, streamSupplier) -> {
                    String capePath = location.getPath();
                    if (capePath.endsWith(".png")) {
                        String filename = capePath.substring(capePath.lastIndexOf("/") + 1);
                        String uuidName = filename.split("\\.")[0];
                        System.out.println("[ClientSideCapes] Added " + uuidName + " texture file to cape filename list");
                        capeFilenames.add(uuidName);
                    }
                });
            });

                for (String fileName : capeFilenames) {
                    try {
                        UUID playerUuid = UUID.fromString(fileName);
                        // Adds lookup key for cape texture
                        ClientAsset.ResourceTexture capeAsset = new ClientAsset.ResourceTexture(Identifier.fromNamespaceAndPath("client-side-capes", fileName));

                        // Inside scanAndRegisterCapes(), after creating capeAsset:
                        Identifier texturePath = capeAsset.texturePath();
                        boolean existsInActivePacks = Minecraft.getInstance().getResourceManager().getResource(texturePath).isPresent();
                        System.out.println("[ClientSideCapes] Path: " + texturePath + " | Found in active packs: " + existsInActivePacks);

                        // Cache the UUID key and capeAsset
                        UUID_CAPE_MAP.put(playerUuid, capeAsset);

                        System.out.println("[ClientSideCapes] Successfully loaded cape lookup key for UUID: " + playerUuid);
                    } catch (IllegalArgumentException e) {
                        System.out.println("[ClientSideCapes] Skipped non-UUID string file format: " + fileName);
                    }
                }

        } catch (Throwable t) {
            t.printStackTrace();
        };
    }
}

