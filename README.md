# Chatly Gadgets — Minecraft Java 1.21.11

This repository contains two separate server/client implementations:

- **Fabric mod** — original client mod and registered gadget blocks.
- **PaperMC plugin** — server-side gadget items, placement and clickable menus, built separately from `papermc-plugin/`.

## PaperMC installation

See [PaperMC plugin instructions](papermc-plugin/README.md). Build the JAR using GitHub Actions workflow **Build Chatly Gadgets Paper plugin**. Install the resulting JAR in the Paper server's `plugins/` folder. Use `/chatly give all` to receive all six devices.

The resource pack is still required for the original 3D models. Paper server owners must configure its download URL/hash in their hosting panel.

## Gadgets

- `speaker` — умная колонка
- `phone` — смартфон
- `pc` — компьютер
- `tv` — телевизор
- `camera` — камера
- `lamp` — умная лампа

The Fabric project and existing datapack are preserved. The Paper plugin is a separate implementation and does not require Fabric on a Paper server.

## Fabric

Original Fabric mod build and pack instructions are preserved in the existing workflow and datapack/resourcepack directories.
