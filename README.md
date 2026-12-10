# Zork but Solo Leveling ⚔️🌙

A terminal-based text adventure inspired by the classic *Zork* and the world of *Solo Leveling*.
Gates have torn open across Seoul, monsters are pouring out, and you're the Hunter who has to walk in.

## Features
- **Gate-based world map:** travel between Seoul, numbered Gates, the Red Gate, a Shop/Rest Spot,
  and the Dungeon, with an ASCII map that fills in as you go.
- **Elemental combat:** weapons and monsters each have an element (Fire, Water, Electric, Light, Dark).
  A good matchup deals double damage and a bad one deals half.
- **Boss fights:** Goblin Lord, Orc Lord, Hydra, Cerberus, Igris, Beru, Baruka, and more, ending with the **Demon King**.
- **Loot & tiers:** items drop from Common up to **Immortal**, shown in colour-coded text.
- **Secret Chamber gacha:** `roll` for Kamish's Wrath, with a pity counter and a progress bar.
- **Shop & rest spot:** buy potions and gear between fights.
- **Save / Load:** progress is saved to JSON files.
- **Music & sound effects:** separate tracks for the menu, dungeons, rest spots, and boss fights.
- **Multiple endings:** reach Ascension... or find out what else is out there.

## Commands
| Command | What it does |
|---|---|
| `go <direction>` | Move to another gate (e.g. `go east`) |
| `attack with <weapon>` | Attack the current enemy |
| `take <item>` / `drop <item>` | Pick up or drop items |
| `use <item>` | Use a potion or special item |
| `info` | Show HP, ATK, Magic, Gold, inventory, and location |
| `map` | Show your map progress |
| `buy <item>` / `leave` | Shop at the rest spot |
| `roll` | Roll for rare loot in the Secret Chamber |
| `help` / `quit` | Show commands / exit the session |

## Tech
- Java 21, Maven
- Gson for save files
- ANSI-coloured terminal UI, Java Sound for audio

## Running
Open the project in IntelliJ (or any Java 21 IDE) and run `io.muzoo.ssc.Main`.
Use a terminal that supports ANSI colours for the best experience.

---
*Built for the Software Systems Construction (SSC) course at MUIC.*
