<div align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/thaumaturge-tweaks">
  <img src="https://img.shields.io/curseforge/dt/1736643?style=for-the-badge&logo=curseforge&color=%23F16436"/>
</a>
<a href="https://github.com/Black-Moss/Thaumaturge-Tweaks">
  <img src="https://img.shields.io/github/last-commit/Black-Moss/Thaumaturge-Tweaks?style=for-the-badge&logo=github&color=%23181717"/>
</a>
</div>

[English Guide](README.md)

# Thaumaturge Tweaks

面向 **[Thaumaturge](https://www.curseforge.com/minecraft/mc-mods/thaumaturge)** 的便利性扩展模组。

为本体模组补充了 REI 配方/信息支持、容器方块扫描功能、Thaumaturge 饰品的 Trinkets 支持，以及研究台与神秘炼金塔界面的操作增强。

## 功能特性

### REI 集成（需要 REI）

为 [Roughly Enough Items](https://www.curseforge.com/minecraft/mc-mods/roughly-enough-items) 添加了Thaumaturge全部内容支持。

### Trinkets 支持（需要 Trinkets）

Thaumaturge 的饰品装在 [Trinkets](https://modrinth.com/mod/trinkets-updated) 槽位中也能正常生效，不再仅限于 Curios —— 两个饰品模组都会识别，可任选其一使用。

### 物品栏扫描拓展

在本体物品栏扫描的基础上，扫描收纳袋或容器物品时会自动扫描其中的全部物品。

支持：
- 所有使用 `DataComponents.CONTAINER` 的物品
- 收纳袋

### 研究台操作增强

为研究台界面提供便利操作：

- **要素调色板**可通过**鼠标滚轮**（悬停在调色板区域）或 **PageUp / PageDown / 方向键**翻页。
- **拖拽合成**——将一个要素拖到另一个要素上释放即可立即合成；按住 **Shift** 可批量合成最多 10 次（材料不足时按实际可用量尽量合成）。
- **要素合成参考（帮助面板）**可通过鼠标滚轮翻页，并可用**退格键**或**鼠标右键**关闭。
- **鼠标右键**点击研究六边形网格上已放置的要素可将其擦除（与左键擦除一致）。

### 神秘炼金塔操作增强

为神秘炼金塔（自动炼金）界面提供便利操作：

- **鼠标滚轮**（悬停在配方网格区域）——上一页/下一页（与点击上下箭头等效）
- **PageUp / PageDown** 或**上下方向键**——上一页/下一页

### 按住 Shift 显示要素图标（要素安瓿 & 水晶碎片）

按住 **Shift** 可直接查看部分含要素物品的**要素图标**（参考 [神秘时代要素注释 Thaumcraft Aspect Annotations](https://github.com/Aedial/Thaumcraft-Aspect-Annotations)，渲染风格亦借鉴了 Avaritia 奇点物品的材料预览）：

- 按住 **Shift** 时，**要素安瓿**与**要素水晶碎片**会以所含的**要素图标**（含要素颜色）渲染，取代其默认的安瓿/碎片贴图——在背包界面、手持状态、掉落物以及 REI 配方界面中均生效。
- 松开 **Shift** 即恢复默认贴图。
- 仅对这两种物品生效，其它物品渲染保持不变。

## 致谢

- **[Thaumaturge](https://www.curseforge.com/minecraft/mc-mods/thaumaturge)**，作者 Leclowndu93150——本模组扩展的父模组。
- **[神秘时代要素注释 Thaumcraft Aspect Annotations](https://www.curseforge.com/minecraft/mc-mods/thaumcraft-aspect-annotations)**，作者 Aedial——要素图标显示功能的灵感来源与参考对象。

## 授权

本模组获得作者授权并开源。

![authorization](authorization.png)

## 许可证

[LGPL-3.0](LICENSE.md)
