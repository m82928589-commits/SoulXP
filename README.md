# SoulXP

SoulXP ist ein Fabric-Mod für **Minecraft Java 26.4.x**.

## Funktionen

- Jeder von einem Spieler getötete Mob gibt zufällig **1 bis 5 Seelen**.
- Der Seelenstand wird anhand der UUID getrennt pro Spieler gespeichert.
- Die Werte bleiben nach einem Neustart der Welt erhalten.
- Der Server synchronisiert den Seelenstand mit dem jeweiligen Client.
- Eine schmale, vertikale blaue Anzeige erscheint links am Bildschirmrand.
- Im Mehrspielermodus verwaltet der Server die Seelenstände aller Spieler.

## Entwicklungsumgebung

- Minecraft: 26.4.1
- Java: 25
- Fabric Loader: 0.20.1
- Fabric API: 0.170.0+26.4.1
- Fabric Loom: 1.20-SNAPSHOT
- Gradle: 9.8.0

## Bauen

Mit Java 25 und Gradle 9.8.0 im Projektordner:

```bash
gradle build
```

Die fertige Mod-JAR liegt anschließend in `build/libs/`.

Alternativ startet der GitHub-Actions-Workflow **Build SoulXP** automatisch bei Pushes auf `main`. Das fertige JAR wird als Workflow-Artefakt bereitgestellt.

## Installation

1. Fabric Loader für Minecraft 26.4.x installieren.
2. Fabric API für Minecraft 26.4.x installieren.
3. Die SoulXP-JAR in den `mods`-Ordner legen.
4. Minecraft mit dem Fabric-Profil starten.

Für einen Mehrspieler-Server muss SoulXP auch auf dem Server installiert sein.
