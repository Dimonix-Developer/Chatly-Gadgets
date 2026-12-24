# Chatly Gadgets — Minecraft Java 1.21.11

This repository publishes **three separate downloads**. Do not mix them:

| Download | What it contains | Where it goes |
|---|---|---|
| **DATAPACK** | Vanilla functions, gadget give/place triggers | Server world → `datapacks` |
| **RESOURCEPACK** | 3D models and item visuals | Every player's Minecraft → Resource Packs |
| **FABRIC MOD (JAR)** | Real registered gadget blocks and full-screen device UI | Fabric client; install on server too for shared modded blocks |

## Separate downloads

Open **Actions** and choose the latest successful run:

- Artifact `Chatly-Gadgets-DATAPACK-1.21.11` — only the Data Pack ZIP.
- Artifact `Chatly-Gadgets-RESOURCEPACK-1.21.11` — only the Resource Pack ZIP.
- Artifact `Chatly-Gadgets-Minecraft-1.21.11` — Fabric mod JAR.

The Data Pack and Resource Pack are independent. A Data Pack cannot automatically install or activate a Resource Pack.

## Aternos / Vanilla installation

1. Upload only the **DATAPACK** ZIP to the selected world's datapacks.
2. Restart the world or run `/reload`.
3. Install and enable the **RESOURCEPACK** ZIP in Minecraft's Resource Packs menu.
4. Run `/function chatly:give` as an operator.

Commands:

| Gadget | Command |
|---|---|
| Smart speaker | `/trigger chatly_spk set 1` |
| Smartphone | `/trigger chatly_phn set 1` |
| Desktop PC | `/trigger chatly_pc set 1` |
| Smart TV | `/trigger chatly_tv set 1` |
| Security camera | `/trigger chatly_cam set 1` |
| Smart lamp | `/trigger chatly_lamp set 1` |
| Remove all placed gadget displays | `/function chatly:remove_all` |

Vanilla Data Pack gadgets are display-entity prototypes. They are not real block IDs and do not provide the Fabric mod's native GUI or arbitrary right-click-in-air handling.

## Fabric mod

The Fabric JAR adds actual registered gadget blocks and a full-screen interface. With the mod installed, right-click the smartphone in the air or against a block to open its interface. Press **Esc** to close it. Right-click a placed gadget block to open that device's interface.

Minecraft: Java 1.21.11 · Java 21 · Fabric Loader and Fabric API required.

Some app pages are still interface prototypes; a visible menu does not imply that an internet browser, Chatly messaging service, games, or real camera hardware is connected.
