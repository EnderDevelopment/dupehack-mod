# Dupe Command (Minecraft Fabric Mod)

Dupe Command is a server-side Fabric mod for Minecraft 1.21.11 that adds a single `/dupe` command which duplicates the item stack currently held in the player's main hand and places the copy into the player's inventory, with any overflow dropped at the player's feet. It is intended for testing anti-cheat and inventory handling on your own servers and for educational purposes only. The command requires operator permission level 2 (gamemasters or higher) by default, so regular players cannot use it unless you explicitly grant them permission.

## Install

1. Install the Fabric Loader for Minecraft 1.21.11 (https://fabricmc.net/use/).
2. Download and install Fabric API (https://modrinth.com/mod/fabric-api) into your `mods` folder.
3. Drop the Dupe Command mod jar into your `mods` folder (server `mods` folder for dedicated servers; it also works client-side in singleplayer).
4. Ensure Java 21 or newer is installed.
5. Start the game or server.

## Use

1. Join your server (or a singleplayer world) with an account that has operator permission level 2 or higher.
2. Hold the item stack you want to duplicate in your main hand.
3. Type `/dupe` in chat and press Enter.
4. A copy of the held stack is added to your inventory; overflow items drop at your feet.
5. You will receive a confirmation message such as `Duplicated 64x Diamond`.
6. If your main hand is empty, the command fails with the message `You are not holding any item.`

Note: This mod duplicates the held stack once per command execution. Use it only on servers you own or are authorized to test.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/8cff7471-afb2-4355-a08b-f0accb22756d?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=8cff7471-afb2-4355-a08b-f0accb22756d
