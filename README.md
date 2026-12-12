# Client Side Capes

This is my first ever attempt at modding Minecraft!
It's been a fun learning experience.

This is a very simple mod that allows for the client-side use of custom capes.
Users can apply custom capes to themselves and any other players, even if their account does not have an official Mojang cape.

More detailed instructions for first time mod setup and installation can be found in the [Tutorial](Tutorial.md)

## Brief Feature Overview: 
1. This mod is supported for Minecraft version 26.1.2 and up for the Fabric modloader only.

2. This mod does not support grabbing capes from any major cape databases (though there are other mods that can do that for you). To add a new cape, place `.png` texture files into the `custom_capes` folder inside your `.minecraft` folder. All capes MUST be named as the desired account's Java `UUID`.

3. There is a basic toggle command feature. For example, to toggle all custom capes off: `/customcapes disable`. Use the `enable` argument to turn on capes.
You can also toggle specfic player capes by passing the player username as an argument to the above command. For example: `/customcapes disable username`

## Thanks:
Kaupenjoe (www.youtube.com/@ModdingByKaupenjoe)

Fabric Docs and Developers (https://docs.fabricmc.net/)

*Various other, more complex Cape Mods used as reference:*

Capes: https://modrinth.com/mod/capes

Client Capes: https://modrinth.com/mod/client-capes (I actually only found this towards the end of the project. It is exactly what I was looking for, but is unfortunately unmaintained)

And of course, a moderately helpful hand from Google AI (Even if it did gaslight and misdirect me at every step lmao. That was a learning experience)

## License

This template is available under the CC0 license. (I don't really understand licensing yet, but I guess its creative commons, public domain, built from the Fabric Modding Template)

-4000Kelvin
