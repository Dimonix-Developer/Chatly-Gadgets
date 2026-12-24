# Chatly Gadgets — PaperMC Edition

Paper plugin for Minecraft Java 1.21.11 / Java 21. It is built separately from the original Fabric mod, so the existing Fabric project remains intact.

## Build

The Paper build workflow compiles this module independently from the Fabric mod and publishes the JAR as a GitHub Actions artifact.

Open the GitHub Actions tab and run **Build Chatly Gadgets Paper plugin**, or push a change under `papermc-plugin/`. Download the artifact `Chatly-Gadgets-Paper-1.21.11`.

For a local build:

```bash
cd papermc-plugin
gradle clean build
```

The JAR is created in `papermc-plugin/build/libs/`.

## Install

1. Stop the Paper server.
2. Copy `Chatly-Gadgets-Paper-1.0.0-paper.jar` into the server's `plugins/` folder.
3. Put the Chatly Gadgets resource pack on the server and configure the server resource-pack URL/hash in `server.properties` or your hosting panel. The plugin does not host the pack.
4. Start the server.
5. Give gadgets with `/chatly give all` or `/chatly give phone`.

## Commands

- `/chatly help`\n- `/chatly status`\n- `/chatly modlist`
- `/chatly give all [player]`
- `/chatly give speaker|phone|pc|tv|camera|lamp [player]`

The `chatly.admin` permission defaults to operators.

## Fabric compatibility bridge\n\nThe Fabric client and Paper plugin share the `chatly_gadgets:bridge` custom payload channel. On joining, the Fabric client sends `HELLO|0.3.1`; the plugin responds with `PAPER|1.21.11|1.0.0-paper`. The client displays a connection confirmation. Use `/chatly status` and `/chatly modlist` to inspect connected clients.\n\nThis is the first compatibility layer (mod detection and version handshake), not full gadget/block-entity synchronization yet.\n\n## Current functionality

- Six original Chatly gadget item types, identified with persistent item data.
- Right-click a gadget on a block to place a persistent display and click hitbox.
- Right-click a placed gadget to open its device menu.
- Phone, PC, TV, camera, speaker and lamp menus.
- TV channel state and lamp state are stored on the placed interaction entity.
- The original Fabric source, datapack and resource-pack models remain in the repository.

## Honest prototype limits

This first Paper port provides server-side items, placement and clickable menus. It does not yet recreate the Fabric client's full-screen native screens, a real web browser, player-to-player messaging backend, live camera view, physical light emission, or an AI speaker connection. Those require separate implementations/integrations. The plugin does not download or install a resource pack automatically; configure a public pack URL in the server panel.

