# Mild

一个让你在和平模式下享受完整怪物生态系统的 Minecraft Fabric 模组。

## 功能特性

所有功能仅在**和平模式**下生效：

### 🐾 怪物生态系统
- **怪物正常生成**：僵尸、骷髅、苦力怕、史莱姆等所有怪物都会自然生成
- **怪物间敌对关系保持**：怪物会攻击彼此（如僵尸攻击村民、骷髅射击苦力怕）
- **Boss可生成**：Wither 和 Ender Dragon 可以正常生成和存在

### 🛡️ 玩家保护
- **怪物不攻击玩家**：所有怪物（包括Boss）都不会将玩家设为攻击目标
- **全局伤害免疫**：玩家不会受到任何伤害（坠落、窒息、岩浆等）
- **负面效果保护**：中毒、凋零、饥饿、缓慢、挖掘疲劳等负面效果被阻止
- **虚空保护**：玩家掉入虚空会被传送至安全位置并恢复满血

### 🍎 食物系统
- **食物可食用**：即使是满饱食度也可以继续食用
- **随机增益效果**：食用食物后会随机获得1-3个增益效果（力量、速度、抗性、再生等）

### ☀️ 亡灵保护
- **亡灵不被阳光灼伤**：僵尸、骷髅等亡灵生物在阳光下不会燃烧

## 版本支持

| 版本 | 状态 |
|------|------|
| Minecraft 1.20.1 | ✅ 已完成 |
| Minecraft 26.2 | ✅ 已完成 |

## 安装

1. 安装 [Fabric Loader](https://fabricmc.net/use/)
2. 安装 [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api)
3. 将 Mild 模组放入 `.minecraft/mods` 目录
4. 启动游戏并设置难度为**和平模式**

## 原理说明

该模组通过 Mixin 技术拦截以下 Minecraft 行为：

- **怪物生成**：拦截 `EntityType.canSpawn()` 和 `SpawnPlacements.checkSpawnRules()`
- **怪物攻击**：拦截 `Mob.setTarget()` 方法
- **怪物消失**：拦截 `Mob.checkDespawn()` 方法
- **食物食用**：拦截 `ItemStack.isEdible()` 方法
- **食物增益**：拦截 `ItemStack.finishUsingItem()` 方法
- **伤害免疫**：拦截 `Player.hurtServer()` 方法
- **负面效果**：拦截 `LivingEntity.addEffect()` 方法
- **虚空保护**：拦截 `Entity.checkBelowWorld()` 方法
- **阳光灼伤**：拦截 `Mob.isSunBurnTick()` 方法

## 许可证

MIT License