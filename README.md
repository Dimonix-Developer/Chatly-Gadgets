# Chatly Gadgets — Minecraft Java 1.21.11 — Chatly Gadgets 2.0

This repository contains two separate server/client implementations:

- **Fabric mod** — original client mod and registered gadget blocks.
- **PaperMC plugin** — server-side gadget items, placement and clickable menus, built separately from `papermc-plugin/`.
- **Fabric ↔ Paper bridge** — versioned `chatly_gadgets:bridge` handshake. A Fabric client reports its mod version when joining; the Paper plugin confirms compatibility and tracks connected modded players.

## PaperMC installation

See [PaperMC plugin instructions](papermc-plugin/README.md). Build the JAR using GitHub Actions workflow **Build Chatly Gadgets Paper plugin**. Install the resulting JAR in the Paper server's `plugins/` folder. Use `/chatly give all` to receive all six devices.

The resource pack is still required for the original 3D models. Paper server owners must configure its download URL/hash in their hosting panel.

## Gadgets

- `speaker` — умная колонка
- `phone` — смартфон
- `tablet` — планшет (добавлен в Fabric 2.0)
- `pc` — компьютер
- `tv` — умный телевизор
- `camera` — камера
- `lamp` — умная лампа

Use `/chatly status` to check the bridge and `/chatly modlist` to list connected Fabric clients. This initial bridge verifies mod presence/version; it does not yet synchronize block entities or native GUI state.\n\nThe Fabric project and existing datapack are preserved. The Paper plugin is a separate implementation and does not require Fabric on a Paper server.

## Fabric

Original Fabric mod build and pack instructions are preserved in the existing workflow and datapack/resourcepack directories.


## Chatly Gadgets 2.0 — Fabric

Версия 2.0 добавляет планшет как отдельный блок и предмет, экран планшета с разделом «Учёба и книги», а также открытие его интерфейса при взаимодействии. Телефон, компьютер, колонка и телевизор сохраняют отдельные интерфейсы.

**Подключение собственной ИИ-модели колонки пока не включено в этот релиз.** Экран ассистента сейчас демонстрационный. Для реального подключения потребуется совместимый API endpoint и формат авторизации; секретные ключи нельзя помещать в исходный код или GitHub. После выбора endpoint будет добавлен безопасный конфиг для локального клиента.
