# Client Side Capes Installation and Usage

## Step 1: Fabric Instance Setup
If you are unfamiliar with the basic steps for setting up Minecraft for modding then plenty of more indepth tutorials exist (see resources below). But you'll need to set up a Modded Minecraft Instance in the launcher using the Fabric installer.

The official Fabric Install Tutorial is here: https://docs.fabricmc.net/players/installing-fabric/windows
A video tutorial (he talks fast, but its okay): https://www.youtube.com/watch?v=v-WNTQh_m5w

You will need the Fabric API in your `mods` folder from here (https://modrinth.com/mod/fabric-api). This is an essential dependency.

## Step 2: Mod Installation
Navigate to the releases page in the GitHub and download the most recent `.jar` file to the .minecraft `mods` folder (same location as Fabric API jar).

## Step 3: Adding a Custom Cape
To actually see your cape, you must enable a resource pack. A template can be found [here](Custom Capes.zip).
Several requirements MUST be satisfied:

1. Cape texture MUST be a PNG file
2. Should be place in the `assets/client-side-capes/textures` directory.
3. File name must match the Java `UUID` for the player account you are adding a cape for. The `UUID` is NOT the same as the account username. You can look up the `UUID` for any account here: https://namemc.com/.

For example, if we wanted to add a custom cape for the `Technoblade` account, the cape file would be named: `b876ec32-e396-476b-a115-8438d83c67d4.png`

(Yes, using the UUID name is a bit inconvenient, sorry)

4. Resource pack MUST be named `Custom Capes.zip` and follow the template directory structure provided.

# Client Side Capes Usage

## Useful info
1. Note that, when enabled, this mod will override a player's official Mojang cape

# Issues / Bugs / Suggestions
If there are any issues or weird behaviors that need resolved, let me know. They certainly may exist.

NOTE: This version of the mod is BRAND NEW and has a lot of rendering and functionality changes due to things that broke when updating to Minecraft version `26.4`.
