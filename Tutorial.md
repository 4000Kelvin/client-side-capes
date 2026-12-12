# Client Side Capes Installation and Usage

## Step 1: Fabric Instance Setup
If you are unfamiliar with the basic steps for setting up Minecraft for modding then plenty of more indepth tutorials exist (see resources below). But you'll need to set up a Modded Minecraft Instance in the launcher using the Fabric installer.

The official Fabric Install Tutorial is here: https://docs.fabricmc.net/players/installing-fabric/windows
A video tutorial (he talks fast, but its okay): https://www.youtube.com/watch?v=v-WNTQh_m5w

You will need the Fabric API in your `mods` folder from here (https://modrinth.com/mod/fabric-api). This is an essential dependency.

## Step 2: Mod Installation
Navigate to the releases page in the GitHub and download the most recent `.jar` file to the .minecraft `mods` folder (same location as Fabric API jar).

Prior to setting up any custom capes ensure that Minecraft launches with the mod working. You should see that a new folder `custom_capes` is created in the `.minecraft` folder (this will be where you place your cape PNG textures).

## Step 3: Adding a Custom Cape
Your cape texture MUST satisfy three requirements:

1. Must be a PNG file
2. Should be place in the `custom_capes` directory
3. File name must match the Java `UUID` for the player account you are adding a cape for. The `UUID` is NOT the same as the account username. You can look up the `UUID` for any account here: https://namemc.com/.

For example, if we wanted to add a custom cape for the `Technoblade` account, the cape file would be named: `b876ec32-e396-476b-a115-8438d83c67d4.png` 

(Yes, using the UUID name is a bit inconvenient, sorry)

# Client Side Capes Usage

## Useful info
1. This mod will load cape files only upon entering a world. So whenever you add a cape you'll need to rejoin the world to view it.
2. Note that, when enabled, this mod will override a player's official Mojang cape.
3. If you ever run into issues with the mod not working or crashing the game on world-load, first try deleting the `client-side-capes.json` file under `.minecraft/config` directory. Sometimes the configuration data for the mod can get corrupted. This will not delete your cape files. If issues persist, let me know.

## Command Usages

*Mod-wide Cape Toggling*

Disable all capes: `/customcapes disable`

Enable all capes: `/customcapes enable`

------------------

*Player-Specific Cape Toggling*

Disable one player cape: `/customcapes disable username`

Enable one player cape: `/customcapes enable username`


# Issues / Bugs / Suggestions
If there are any issues or weird behaviors that need resolved, let me know. They certainly may exist.
