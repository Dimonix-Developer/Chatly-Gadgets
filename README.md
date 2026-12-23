# Chatly Gadgets

A Fabric mod adding interactive smart-home gadgets to Minecraft.

## Planned gadgets

- Smart Speaker — placeable speaker block; planned CHT-1 assistant integration.
- Smartphone / charging dock.
- Desktop computer.
- Smart TV.
- Security camera.
- Smart lamp.

## Minecraft compatibility

Target range: **Minecraft 1.20.1 through 26.3**.

This range cannot safely be delivered as one universal JAR. Minecraft and Fabric APIs change between releases, so Chatly Gadgets will publish separate version-specific JARs and use separate compatibility source sets where required.

The compatibility matrix will be expanded release-by-release. A version is considered supported only after its dedicated build succeeds; the README and release assets will list tested versions.

## Loader

Fabric. Install the matching Fabric Loader and Fabric API version for the Minecraft version you play.

## Status

Project bootstrap. The mod implementation and automated version builds are being added next. No playable JAR is published yet.

## Security and assistant connection

The planned CHT-1 connection must use a server-side bridge. Never put API keys or private tokens into the mod JAR or a public repository.
