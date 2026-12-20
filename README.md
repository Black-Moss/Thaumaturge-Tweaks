<div align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/thaumaturge-tweaks">
  <img src="https://img.shields.io/curseforge/dt/1736643?style=for-the-badge&logo=curseforge&color=%23F16436"/>
</a>
<a href="https://github.com/Black-Moss/Thaumaturge-Tweaks">
  <img src="https://img.shields.io/github/last-commit/Black-Moss/Thaumaturge-Tweaks?style=for-the-badge&logo=github&color=%23181717"/>
</a>
</div>

[中文指南](README_ZH.md)

# Thaumaturge Tweaks

A quality-of-life addon mod for **[Thaumaturge](https://www.curseforge.com/minecraft/mc-mods/thaumaturge)**.

It adds REI recipe/information support for Thaumaturge's crafting systems, container block scanning, Trinkets support for Thaumaturge accessories, and enhanced controls for the Research Table and Thaumatorium screens.

## Features

### REI Integration (Requires REI)

Adds full support for Thaumaturge content in [Roughly Enough Items](https://www.curseforge.com/minecraft/mc-mods/roughly-enough-items).

### Trinkets Support (Requires Trinkets)

Thaumaturge accessories now work when equipped in a [Trinkets](https://modrinth.com/mod/trinkets-updated) slot, not only in Curios — both accessory mods are checked, so you can keep using either one.

### Inventory Scanning Extensions

Builds on Thaumaturge's inventory scanning to automatically scan everything inside bundle and container items.

Compatible:
- Bundle
- All items that use `DataComponents.CONTAINER`

### Research Table Controls

Quality-of-life enhancements for the Research Table:

- Scroll the **aspect palette** with the **mouse wheel** (hover over the palette) or the **PageUp / PageDown / arrow keys**.
- **Drag-and-drop combining** — drop one palette aspect onto another to combine them instantly; hold **Shift** to batch-combine up to 10 times (as many as your available materials allow).
- The **aspect combination helper panel** can be paged with the mouse wheel and closed with **Backspace** or the **right mouse button**.
- **Right-click** a placed aspect on the research hex grid to erase it (same as left-click erase).

### Thaumatorium Controls

Quality-of-life controls for the Thaumatorium (automatic alchemy) screen:

- **Mouse wheel** over the recipe grid — previous/next page (same as clicking the up/down arrows)
- **PageUp / PageDown** or **Up/Down arrow keys** — previous/next page

### Aspect Icons on Shift (Essentia Phial & Crystal Shards)

Hold **Shift** to see the actual **aspect icon** on certain aspect-carrying items (inspired by [Thaumcraft Aspect Annotations](https://github.com/Aedial/Thaumcraft-Aspect-Annotations); the render also borrows the material-preview style of Avaritia's singularity items):

- While **Shift** is held, **Essentia Phials** and **Essentia Crystal Shards** render as their contained **aspect icon** (including the aspect's color) instead of the phial/shard texture — in GUIs, in hand, as dropped items, and in REI entry panels.
- Releasing **Shift** restores the default item texture.
- Only these two items are affected; other items keep their normal rendering.

## Credits

- **[Thaumaturge](https://www.curseforge.com/minecraft/mc-mods/thaumaturge)** by Leclowndu93150 — the parent mod this addon extends.
- **[Thaumcraft Aspect Annotations](https://github.com/Aedial/Thaumcraft-Aspect-Annotations)** by Aedial — the aspect icon display feature is inspired by and references this mod.

## Authorization

This mod is open-sourced with the author's permission.

![authorization](authorization.png)

## License

[LGPL-3.0](LICENSE.md)
