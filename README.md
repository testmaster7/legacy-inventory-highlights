# Legacy Inventory Highlights

Made by testmaster7 · [Discord](https://discord.gg/1989xcpvp) · [Latest release](https://github.com/testmaster7/legacy-inventory-highlights/releases/tag/v2026.12.17)

## Fabric downloads

Choose one JAR for your exact Minecraft version. Remove any older copy from your mods folder. Install the matching [Fabric API](https://modrinth.com/mod/fabric-api). Use Java 21 for 1.21.x or Java 25 for 26.x.

[Mod Menu](https://modrinth.com/mod/modmenu) is optional. Open **Mods → Legacy Inventory Highlights → Configure** to change settings. The interface follows Minecraft’s language setting for Spanish, French, German and Japanese, with English as the fallback.

| Minecraft | Download |
| --- | --- |
| 26.4 | [Download 26.4](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B26.4.jar) |
| 26.3 | [Download 26.3](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B26.3.jar) |
| 26.2 | [Download 26.2](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B26.2.jar) |
| 26.1.2 | [Download 26.1.2](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B26.1.2.jar) |
| 26.1.1 | [Download 26.1.1](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B26.1.1.jar) |
| 26.1 | [Download 26.1](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B26.1.jar) |
| 1.21.11 | [Download 1.21.11](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.11.jar) |
| 1.21.10 | [Download 1.21.10](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.10.jar) |
| 1.21.9 | [Download 1.21.9](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.9.jar) |
| 1.21.8 | [Download 1.21.8](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.8.jar) |
| 1.21.7 | [Download 1.21.7](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.7.jar) |
| 1.21.6 | [Download 1.21.6](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.6.jar) |
| 1.21.5 | [Download 1.21.5](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.5.jar) |
| 1.21.4 | [Download 1.21.4](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.4.jar) |
| 1.21.3 | [Download 1.21.3](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.3.jar) |
| 1.21.2 | [Download 1.21.2](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.2.jar) |
| 1.21.1 | [Download 1.21.1](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.1.jar) |
| 1.21 | [Download 1.21](https://github.com/testmaster7/legacy-inventory-highlights/releases/download/v2026.12.17/legacy-inventory-highlights-1.0.1%2B1.21.jar) |

A client-side Fabric mod for Minecraft Java. Axes start light purple and shields start gold. The color sits behind the item icon, leaving the durability bar and stack count visible.

## Install and use

1. Join a world and press **Y**. Choose **Axe** or **Shield**, drag the marker around the color wheel, and use the vertical bar to adjust brightness. The item previews update as you drag.
2. Select **Done** or press **Esc** to save. Open your inventory to see both colors. The mod highlights your backpack, hotbar row, and offhand in inventory screens, including your own slots when a container is open.

You can also open the picker from your personal inventory when your cursor and crafting grid are empty. In Creative, use the player inventory tab. To rebind **Y**, open **Options → Controls → Key Binds → Inventory** and find **Open inventory highlight settings**.

## Build on GitHub

1. Create a repository named `legacy-inventory-highlights` on GitHub and turn on **Add README**. [Create a repository](https://github.com/new)
2. Extract the source ZIP on your computer. In the repository choose **Add file → Upload files**. From the extracted folder, drag in the `src` and `gradle` folders plus `build.gradle`, `settings.gradle`, `gradle.properties`, `gradlew`, and `gradlew.bat`. Commit the upload.
3. In the repository root choose **Add file → Create new file**. For the filename enter `.github/workflows/build.yml`. Open the matching file from the extracted ZIP in a text editor and paste its contents into GitHub. Commit it to the default branch.
4. Open **Actions → Build mod** and select the latest run. When it shows a green check, download **legacy-inventory-highlights-1.21.11** under **Artifacts**. Extract that ZIP to get the installable JAR.

If you already pushed the whole project with Git, the included workflow runs on each push. For a local build, use Java 21 and run `gradlew.bat build` on Windows or `bash gradlew build` on Linux or macOS. The finished JAR is in `build/libs`.
