# Chatly Gadgets — Vanilla Edition (Minecraft Java 1.21.11)

This repository contains two separate packs:

- `datapack/` — server-side functions and gadget placement triggers. No mod loader or JAR required.
- `resourcepack/` — client-side 3D item models. Every player who wants to see the custom models must enable this pack.

## Install on Aternos

1. Download the **Chatly-Gadgets-Vanilla-1.21.11.zip** artifact from the latest successful `Package Vanilla Packs` workflow.
2. Upload the datapack ZIP to the world's `datapacks` folder using the supported Aternos world/datapack upload flow.
3. Restart the world or run `/reload`.
4. Install the resource-pack ZIP in the Minecraft Java client's resource packs and enable it.
5. As an operator, run `/function chatly:give`.

## Commands

| Gadget | Command |
|---|---|
| Smart speaker | `/trigger chatly_spk set 1` |
| Smartphone | `/trigger chatly_phn set 1` |
| Desktop PC | `/trigger chatly_pc set 1` |
| Smart TV | `/trigger chatly_tv set 1` |
| Security camera | `/trigger chatly_cam set 1` |
| Smart lamp | `/trigger chatly_lamp set 1` |
| Remove all placed gadget displays | `/function chatly:remove_all` |

Placement commands create a 3D `item_display` one block above the player. These are visual prototypes: they do not yet have solid block collision, redstone behavior, or right-click menus. The datapack does not add actual new block IDs to Vanilla Minecraft.

## Build

GitHub Actions packages the datapack and resource pack into separate ZIP files whenever files change.
