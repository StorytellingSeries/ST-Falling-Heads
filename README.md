# <img src="docs/imgs/STFallingHeads.png" width=64px/> [ST] Falling Heads
<sub>Let`s drop a head!</sub>

---

Simple flexible Minecraft **paper** plugin for players heads drops.

Tested on versions from 1.20.6 to 26.3. *(including Folia)*

---
## Features:

- Choose which entities can cause a player’s head to drop on death and set a separate drop chance for each. (`SELF` type  supported!)
- Optional charged creeper requirement. For vanilla-like behavior, require creepers to be charged before they can cause a player head to fall-off.
- Customizable head names and lore. (**MiniMessage** format and **PlaceholderAPI** support!)
- `fallingheads.invincible` permission! With this permission, you won’t lose your head!

---
## Limitations:

- Head drops are limited to players. (No mobs heads drop)
- Killer is required for a head to drop.

You can offer your ideas and suggestions - [HERE](https://github.com/StorytellingSeries/ST-Falling-Heads/issues).

---
## Configuration:

```yml
#Entities that can trigger a player head drop. Format: `ENTITY:PERCENTAGE`
#`SELF` - player died by his own hand.
#Search entity types: https://hub.spigotmc.org/javadocs/bukkit/org/bukkit/entity/EntityType.html#enum-constant-summary
drop_initiators:
  - 'CREEPER:100'
  - 'SELF:50'
  - 'PLAYER:10'

#Vanilla‑like behavior of the head falling off upon death from a charged creeper. It only works if `CREEPER` is listed in "dropInitiators".
required_charged_creeper: true

#If true - head will have a custom name.
custom_skull_name: false
#Custom head name. (<player_name> is player name, <killer_name> is killer name. You also can use PlaceholderAPI placeholders if PlaceholderAPI installed)
#MiniMessage format
skull_name: "<color:#FFFFFF><player_name> head."

#If true - head will have a custom lore.
custom_skull_lore: false
#Custom head lore. (<player_name> is player name, <killer_name> is killer name. You also can use PlaceholderAPI placeholders if PlaceholderAPI installed)
#MiniMessage format
skull_lore:
  - "<color:#2E030F>Killer: <killer_name>"
```

---

[<img src="docs/imgs/discord.png" width=128px/>](https://discord.gg/zmJ34PzhXu)

