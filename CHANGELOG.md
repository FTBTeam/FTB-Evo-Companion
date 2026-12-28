# Changelog

## [26.1.2.39]

### Fixed

- Mahou Tsukai's Strengthening permanently removing Unbreakable from items that were already unbreakable (FTBTeam/FTB-Modpack-Issues#14420)
- Industrial Foregoing Hydroponic Bed not replanting crops (FTBTeam/FTB-Modpack-Issues#14400)
- Stopped EIO ME Conduits form reloading a chunk thats in the middle of unloading a chunk (FTBTeam/FTB-Modpack-Issues#14364)

## [26.1.2.38]

### Fixed

- Laser IO count filter fix

## [26.1.2.37]

### Fixed

- Apothic Spawners' Initial Health stat having no effect, because Natural Sizes healed every newly spawned mob to full health
- Removed AE2WTLib Mixin - No Longer Needed 
- Server crash when a LaserIO fluid inserter with a Count Filter pointed at a tank already holding more than the filter's amount (FTBTeam/FTB-Modpack-Issues#14352)

## [26.1.2.36]

### Added

- Mahou Tsukai spells use custom catalysts for some recipes
- 
- Nerfed Mycelial Reactor output

## [26.1.2.35]

### Fixed

- Pulling FE out of an ME Interface or Pattern Provider with an Induction Card deleting its items and fluids (FTBTeam/FTB-Modpack-Issues#14096)
- Fixed JEI not properly displaying VAT multipliers 
- Fixed Dupe Bug with Evilcraft Eternal Water Block allowing infinite fluid other than water to export

## [26.1.2.34]

### Fixed

- Ender IO Capacitor Banks creating power out of nothing when another block tested a transfer into them first, such as an Energy Meter feeding a conduit that also touches the bank
- Pulling FE out of an ME Interface or Pattern Provider with an Induction Card deleting its items and fluids (FTBTeam/FTB-Modpack-Issues#14096)

## [26.1.2.33]

### Added

- Added JEI category for Hostile Neural Networks Data Center, shows the model and the output

### Fixed

- Data Center screen showing empty slots for drops that exceeded the items max stack size

## [26.1.2.32]

### Fixed

- Server crash when a pipe, a neighbouring block or the Vat itself read the fluid tanks of an Ender IO Vat (FTBTeam/FTB-Modpack-Issues#14093)

## [26.1.2.31]

### Changed

- Faster world loading and resource reloads
- Advanced Loot Info no longer delays server start or `/reload`

### Fixed

- Client crash when opening the output side config of an Advanced AE machine next to an Oritech Portable Tank (pedroksl/AE2AddonLib#7)

## [26.1.2.30]

### Fixed

- Crash with Sophisticated Core 1.5.39, which moved the Tank Upgrade's Experience Bottle handling to a new class. The XP fluid unification follows it there, so bottles filled from or emptied into a Tank Upgrade still use the pack's single XP fluid

## [26.1.2.29]

### Fixed

- Dragon Forges doing nothing inside a claim with mob griefing off. Claims still block wild dragons, but a dragon owned by a member of the claiming team can now power the forge (FTBTeam/FTB-Modpack-Issues#13905)

### Removed

- Ender IO Evolution Eternal Creative Power blocks already placed in a world are removed when their chunk loads (FTBTeam/FTB-Modpack-Issues#14041)

## [26.1.2.28]

### Fixed

- Hephaestus Tools Workbench not showing the part slot for a tool at full durability, so a part could only be swapped after the tool took damage (FTBTeam/FTB-Modpack-Issues#13963)
- Game crashing on load with Ice and Fire CE 2.2: the Dragon Egg in Ice fix is removed, since Ice and Fire now handles empty and unknown egg colours itself
- Iron Jetpacks recipes moved from JEI into an AE2 Pattern Encoding Terminal filling the grid with Undefined capacitors, thrusters and jetpacks.

### Removed

- Ice and Fire mixin for dragon prey damage on the client, handled by Ice and Fire CE 2.2 itself now

## [26.1.2.27]

### Added

- Armory Overclock upgrade for LTX Industries machines, made in the Fabricator from Adamantite, Aeternium and Aurichalcum. It stacks with the Power Supply Unit: rank I is x1.33 speed for x1.5 energy, rank II x1.67 speed for x2 energy, rank III x2 speed for x3 energy (FTBTeam/FTB-Modpack-Issues#13940)

### Changed

- FTB Fabricator energy, power and tick numbers in JEI, Jade and the machine screen use thousands separators

### Fixed

- Client memory climbing until the game lagged while wearing Quantum Armor (FTBTeam/FTB-Modpack-Issues#13934)
- FTB Skyline, FTB Fabricator and Beast Trophy items slowly using more client memory over a long session
- Paradox Machine restoring mobs with their held items and armor, which let players duplicate items
- Players disconnecting when opening a wireless pattern encoding terminal whose slots held an item with a registry component, such as an Ars Magica Infinity Orb; ae2wtlib's terminal and magnet card now save their slots with registry context (FTBTeam/FTB-Modpack-Issues#13935)
- FTB Armory metal blocks upgrading a Spawner that has not reached the previous tier: Adamantite needs Thundering Spawner Upgrade Rune stats, Aeternium needs Adamantite stats and Aurichalcum needs Aeternium stats (FTBTeam/FTB-Modpack-Issues#13838)
- Witchery Witches Oven using up a Neo Vitae Lava Crystal after one burn instead of keeping it in the fuel slot (FTBTeam/FTB-Modpack-Issues#13942)
- EnderIO capacitors not going into the Powah Energizing Orb or other non-EnderIO blocks by right-click: the EnderIO Evolution batch install only reacts to EnderIO machines now (FTBTeam/FTB-Modpack-Issues#13861)

## [26.1.2.26]

### Fixed

- Armadillo Infestation farms not spawning silverfish (FTBTeam/FTB-Modpack-Issues#13862)
- AE2 only pulling one stack at a time from a Dank, so autocrafts needing more than a stack failed (FTBTeam/FTB-Modpack-Issues#13910)

## [26.1.2.25]

### Added

- Toggle Sword Block keybind, unbound by default; with Sword Block off, right-clicking with a sword uses an off-hand bow instead of blocking (FTBTeam/FTB-Modpack-Issues#13781)
- Unarmed hits ignore part of the target's armor, scaling with the attacker's Apotheosis world tier: 20% in Haven, 35% in Frontier, 50% in Ascent, 65% in Summit and 80% in Pinnacle, set by `unarmed_armor_bypass_base` and `unarmed_armor_bypass_per_tier` (FTBTeam/FTB-Modpack-Issues#13887)

### Changed

- Replication's Replicator Motor never fails a print at any speed setting

### Fixed

- A Witchery Ritual of Binding started by a fake player, such as a Just Dire Things Clicker, binding the Statue of Hobgoblin Patron to that fake player, which disconnected nearby players and deleted the statue; the statue now binds to the player who owns the fake player (FTBTeam/FTB-Modpack-Issues#13883)
- A Reliquary Rending Gale on an active Pedestal crashing the server when its feather charge runs out; any Reliquary item can now empty its stored charge slot (FTBTeam/FTB-Modpack-Issues#13873)
- AE2 wireless terminals and portable cells in a Curios slot keep what you put in their crafting grid and their settings, and the terminal hotkey opens a Wireless Crafting or Universal Terminal in a Curios slot as the full crafting terminal instead of the plain ME terminal (FTBTeam/FTB-Modpack-Issues#13633)
- Temp fix for MF & CTM dynamic resources
- Challenge Board leaderboard never reaching 100% for a team that finished the chapter; repeatable quests now count as complete once done, even after they reset (FTBTeam/FTB-Modpack-Issues#13784)
- Ice and Fire dragons gaining another set of boss health, armor and damage bonuses every time they are released from a Dragon Horn; a released dragon now keeps the boss stats it already had (FTBTeam/FTB-Modpack-Issues#13820)
- Applied Flux Flux Accessors, FE Export Buses and pipes pulling from a Flux Accessor getting no FE from energy storage behind an FE Storage Bus; the storage bus guard added for FTBTeam/FTB-Modpack-Issues#13706 is removed, since Applied Flux 1.0.4 now handles that case itself (FTBTeam/FTB-Modpack-Issues#13825)
- MFFS Remote Controller disconnecting you when the linked projector is in a loaded chunk outside your view distance; it now says the projector is too far away instead (FTBTeam/FTB-Modpack-Issues#13829)
- Shakedown copying an item from a player's inventory on PvP kills, and copying a mob's held items and armor; it now never procs on players and only copies drops from the mob's loot table (FTBTeam/FTB-Modpack-Issues#13818)
- Simply Winged no longer writes a log line on every entity interaction, which caused long server freezes when Clickers or players interacted with mobs quickly (FTBTeam/FTB-Modpack-Issues#13896)

## [26.1.2.24]

### Fixed

- Iron Furnaces factory Auto Split turning one metal's FTBIC Crushed Ore, Washed Ore or Refined Concentrate into another metal's; Auto Split now only balances stacks of the same metal (FTBTeam/FTB-Modpack-Issues#13805)

### Changed

- Hephaestus Tools traits Demonic, Nautical, Dragonfire, Dragonfrost and Dragonstorm are now data traits on Hephaestus Tools 1.0.9's own trait system, so they show in the tool tooltip, the part tooltip and the Workbench like the built-in traits; the materials that carry them are set in the pack's material files

### Removed

- Hephaestus Tools mixins for the gold tier remap, harvest tag checks, tool recalculation, trait tooltips and removed materials, all handled by Hephaestus Tools 1.0.9 itself or by pack data now (titammods/hephaestustools#10, #11, #15)
- Magical and Magically Jagged tool traits, whose Thaumium and Void Metal materials only load with Thaumaturge

## [26.1.2.23]

### Fixed

- Potatoes, Carrots and other crops with a Productive Farming yield stat dropping extra crops when broken before they are fully grown; the yield bonus now only applies to fully grown crops (FTBTesting/Testing-Issues#4756)
- Advanced AE Quantum Computer losing its in-progress crafting jobs, and the items in them, when the world is reloaded or the area is unloaded; saved jobs and the Quantum Computer's settings now load correctly (FTBTeam/FTB-Modpack-Issues#13660)
- Damage Reflection reflecting a player's own damage back onto them, which hurt players after every Apothic Gateways wave (FTBTeam/FTB-Modpack-Issues#13692)
- Cloud in a Bottle and the Athletics extra jump skills using up both double jumps on one press; each source now gives its own jump (FTBTeam/FTB-Modpack-Issues#13710)
- Pipes and AE2 Pattern Providers putting items and fluids into the FTB Fabricator's output slots and output tank, and pulling from its inputs; automation now only inserts into inputs and only extracts from outputs (FTBTeam/FTB-Modpack-Issues#13716)
- Ars Magica Legacy Falling Star damaging its own caster; the caster is now spared, as the spell's book page says and as Fire Rain and Blizzard already do (FTBTeam/FTB-Modpack-Issues#13723)
- Client crash ("zip file closed") when resource packs or the High Contrast setting change while in a world near Ender IO conduits; a conduit drawn mid-reload is skipped for that frame instead of crashing (FTBTeam/FTB-Modpack-Issues#13731)

### Removed

- Six fixes that are now in the mods themselves: the Ars Magica Legacy altar empty-stack crash, config-before-load crash, empty Life Ward resync and Dig spell losing block entity contents (Ars Magica Legacy 1.7.1, MinecraftschurliMods/Ars-Magica-Legacy#503, #504, #505), the Oritech Fertilizer opening the Destroyer screen (Oritech 2.0.0-exp12), and the Crafting Station side slot stack clamp (Crafting Station JEI 2.2.1)
- The Replication dedicated server GuideME fix, now in Replication 1.2.8 (Buuz135/Replication#120)

## [26.1.2.22]

### Fixed

- Dedicated servers failing to start because Replication builds its GuideME guide during mod loading, which loads client-only classes; the guide is now only built on clients

## [26.1.2.21]

### Fixed

- Server crash when an Applied Flux storage bus reads FE from a Flux Accessor on the same network; the storage bus no longer moves FE while an energy transfer is already in progress (FTBTeam/FTB-Modpack-Issues#13706)
- Work around for stalling threshold export bus
- EnderIO Wired and Wireless Chargers using power without charging items from other mods, such as the Scannable scanner; the charge now stays on the item (FTBTeam/FTB-Modpack-Issues#13704)
- Game crashing when holding a Dank with Bridging Mod's placement assist active, because Bridging Mod called a Dank Storage method that no longer exists (FTBTeam/FTB-Modpack-Issues#13703)
- Disconnect when opening an Oritech Fertilizer, which used the Destroyer's screen; it now opens its own Fertilizer screen (FTBTeam/FTB-Modpack-Issues#13694)
- GuideME's Open Guide key and Logistics Networks' Primary and Secondary Interaction keys being unbound on installs made before the pack set their defaults; on first launch they are set to G, left click and right click if they are still unbound
- Spawners in existing worlds flooding the server log with equipment errors when their mob was saved holding an item from a mod that is no longer in the pack; the missing items are dropped from the spawner's saved mob the first time it loads

### Removed

- Thaumaturge mixins for warp wards, infusion stability, research and JEI instability display and the wand vis discount tooltip, since Thaumaturge is no longer in the pack
- FTB Ultimine drop release fix, since FTB Ultimine 26.1.2.6 always drops what a failed break collected
- The 58 Hephaestus molten metal fluids (`ftb:molten_*`) and their buckets, since Hephaestus 1.0.16 adds the same fluids as `hephaestus:molten_*`. Fluids, fluid blocks and buckets saved under the old ids turn into the Hephaestus ones when a world loads
- Thaumium and Void Metal Hephaestus Tools materials being hidden without Thaumaturge, since Hephaestus Tools 1.0.7 only loads them when Thaumaturge is installed
- Energy Meter recursion guard, since Energy Meter 0.5.1 stops a meter from forwarding energy back into itself
- Stellaris oil mixins for the Pumpjack, Fuel Refinery and Refinery fluid slot, since Stellaris 2.0.8 accepts any `c:oil` fluid and the Pumpjack fluid is now set with `oilConfig.pumpjackFluid`
- Power Armor support (Armor Modification Table persistence, Solar module charging, JEI recipes, keybind and recipe sync), since Power Armor is no longer in the pack
- Witchery Arthana save and load fix, since Witchery now keeps a placed Arthana's dagger and no longer saves an empty one

## [26.1.2.20]

### Fixed

- Items and XP orbs disappearing everywhere on the server until a restart after an FTB Ultimine break failed partway; the break now always drops what it collected

## [26.1.2.19]

### Added

- Plunder (`ftb:axe_plunder`) skill attribute: when you kill with an axe in your main hand, its Fortune adds twice its level as Looting, up to your Plunder
- Thrown weapon skill attributes for the new Thrown Weapons path in the Ranged tree: `ftb:thrown_damage`, `ftb:thrown_velocity`, `ftb:thrown_durability`, `ftb:run_through` (extra pierce), `ftb:thrown_pin`, `ftb:ricochet` (hits bounce to nearby enemies), `ftb:doom` (blindness, Slowness IV and bonus damage against wounded targets, on a cooldown) and `ftb:volley` (chance to throw extra copies). Thrown weapons are the `ftb:thrown_weapons` item tag and `ftb:thrown_projectiles` entity tag, plus any trident

### Changed

- Incendium mob and entity functions are run from one pass over loaded entities each tick instead of the datapack clock's `@e` scans; the pack's clock falls back to the scans when the companion is not loaded

### Removed

- Architectural Building Wand world id fix, no longer needed with Building Wand 1.3

### Fixed

- Modular Drones made in the Drone Assembler disappearing on save or relog, from the inventory and from the drone slot; the assembler now creates the drone from the registered item, so it saves (FTBTeam/FTB-Modpack-Issues#13553)
- Client crash entity render edgecase
- Crash when loading a world with FrostBear 2.0.0; igloo guardian spawns are still disabled
- Crash on startup with GeOre 8.1.0 and Growth Accelerator Tiers; Growth Accelerator Tiers now hooks budding GeOre growth at the right spot again
- Server crash loop when an edge case between Energy Meter and an EnderIO energy conduits
- Players near an Ice and Fire ice dragon egg being disconnected when it freezes over
- Temp JDT Fix for pocket gen
- Client crash while joining a world when Ars Magica Legacy read its server config before it loaded
- Ars Magica Legacy Dig spells deleting blocks that drop from their block entity, such as AE2 cables and terminals
- Power Armor Solar module only charging the piece it is fitted to; it now charges every powered armor piece you wear
- Occultism storage refusing to give items whose data changes when sent to the client, such as some affixed Apothic Compats curios
- EvilCraft Spiked Plates generating blood from entities in the `ftbevolutioncompanion:spiked_plate_blacklist` entity tag, such as training dummies that never die

## [26.1.2.18]

### Added

- Adamantite, Aeternium and Aurichalcum Turbine Coil blocks for Colossal Reactors turbines

### Fixed

- Mining Gadgets not giving Mining skill experience
- The LTXI drill's Vein Mine upgrade not giving Mining skill experience for the extra blocks it breaks
- Removed starcatcher payload fix (now fixed in the mod)

## [26.1.2.17]

### Changed

- Hats compat rolled back to Hats 1.2.0 for stability issues

## [26.1.2.16]

### Fixed

- Creative inventory search showing no results on servers
- Stopped structure-placed boss invaders rolling their gear with the server thread's random from worldgen threads (FTBTeam/FTB-Modpack-Issues#13558)
- edgecase crash (FTBTeam/FTB-Modpack-Issues#13557)
- Skill XP from stats worth less than half a point per award, such as swimming, rounding to nothing; those fractions now add up, and stats worth half a point or more pay what they did before
- Shift-clicking an item in a Colossal Reactors Turbine Resource Port screen duplicating it up to a full stack; (FTBTeam/FTB-Modpack-Issues#13573)
- Nutritional nutrients decaying and changing for Witchery vampires, who cannot eat normal food; a vampire's nutrients now stay at 50% (FTBTeam/FTB-Modpack-Issues#13549)
- Mining a Fabricator losing its stored energy and fluids; the dropped Fabricator now keeps its items, fluids and energy and puts them back when placed
- Biomass rate fix (FTBTeam/FTB-Modpack-Issues#13575)
- `/givehat` working with Hats 3.0.0; it now unlocks through Hats' own unlock store, so the toast, sync and collection advancements match a normal unlock

### Removed

- The Hats equip packet fix, which Hats 3.0.0 no longer needs

## [26.1.2.15]

### Added

- additional compat for dynamic resources
- Lancer cooldown reduction skill attribute, so spear skills can shorten the Lancer cooldown

### Changed

- Treasure Goblin escape window 10 s -> 20 s, and its run speed multiplier 1.4 -> 1.1

### Fixed

- Power Armor's Armor Modification Table no longer loses its armor piece when the chunk unloads (FTBTeam/FTB-Modpack-Issues#13502)
- JEI improved compat for jetpacks
- Crash with Stellaris 2.0.7 when a Stellaris fluid slot is used; Oritech oil is accepted by its fluid slots and machines again
- Full Agritech planters keep exporting into the inventory below (FTBTeam/FTB-Modpack-Issues#13499)
- Singleplayer worlds with characters like `?` in their name no longer disconnect on join (FTBTeam/FTB-Modpack-Issues#13506)

## [26.1.2.14]

### Fixed

- data remapping to internal and mc ids

## [26.1.2.13]

### Changed

- internally registered player attibutes for puffskill magic bonuses

### Fixed

- Players on worlds that had Thaumaturge no longer lose their saved attributes, such as Paraglider stamina vessels, after it is removed

## [26.1.2.12]

### Fixed

- Crash on startup when Ars Magica Legacy is not installed
- Warnings and errors in the log when Thaumaturge is not installed

## [26.1.2.11]

### Changed

- The XyCraft Flare Rod no longer needs XyCraft's experimental features, so new worlds no longer have them turned on and no longer show the experimental settings warning

### Fixed

- XyCraft Flares and the beams between them not showing with an Iris shaderpack on

## [26.1.2.9]

### Fixed

- Client crash when an Ars Magica Legacy altar uses up a dropped ingredient during spell crafting (FTBTesting/Testing-Issues#4627)
- Disconnect when opening a XyCraft tank valve with Sophisticated Inventory Interactions installed

## [26.1.2.8]

### Added

- Shift-clicking a Fabricator input tank empties it, so a wrong fluid no longer gets stuck (FTBTesting/Testing-Issues#4643)

## [26.1.2.7]

### Fixed

- Skill XP from dealing damage dropping the leftover fraction of every hit, so weak hits like shotgun pellets on the Ender Dragon gave no Gunnery XP at all

## [26.1.2.6]

### Removed

- The SG Economy coin display fix, which SG Economy now does itself and which would have crashed the game with the updated mod

## [26.1.2.5]

### Fixed

- Crash on launch with Thaumaturge 1.0.1
- Focus Power skills not boosting Thaumaturge spells, and casting Thaumaturge spells not giving Magic skill XP
- Magical Hephaestus tools not spawning aspect orbs when mining ores

## [26.1.2.4]

### Fixed

- Pipez item pipes not feeding the FTB Skyline

## [26.1.2.3]

### Fixed

- Lootr containers looking up and copying their loot data every tick, adding server lag and memory use
- Ars Magica Legacy resending the Life Ward state of every living entity to clients every tick

## [26.1.2.2]

### Fixed

- LTX Industries recipes in JEI no longer flicker to an empty fluid slot when the recipe accepts more than one fluid
- FTB Skyline bays now each feed their own kind of task in the selected quest, so items go in while an energy or fluid task is selected, and the other way round

## [26.1.2.1]

- Initial release for Evo Companion 2
