# Legacy Inventory Highlights

A client-side Fabric mod for Minecraft Java 1.21.11. Axes start light purple and shields start gold. The color sits behind the item icon, leaving the durability bar and stack count visible.

## Install and use

1. Put the mod JAR and Fabric API for Minecraft 1.21.11 in your instance's `mods` folder. Use Fabric Loader 0.18.4 or newer.
2. Join a world and press **Y**. Choose **Axe** or **Shield**, drag the marker around the color wheel, and use the vertical bar to adjust brightness. The item previews update as you drag.
3. Select **Done** or press **Esc** to save. Open your inventory to see both colors. The mod highlights your backpack, hotbar row, and offhand in inventory screens, including your own slots when a container is open.

You can also open the picker from your personal inventory when your cursor and crafting grid are empty. In Creative, use the player inventory tab. To rebind **Y**, open **Options → Controls → Key Binds → Inventory** and find **Open inventory highlight settings**.

## Build on GitHub

1. Create a repository named `legacy-inventory-highlights` on GitHub and turn on **Add README**. [Create a repository](https://github.com/new)
2. Extract the source ZIP on your computer. In the repository choose **Add file → Upload files**. From the extracted folder, drag in the `src` and `gradle` folders plus `build.gradle`, `settings.gradle`, `gradle.properties`, `gradlew`, and `gradlew.bat`. Commit the upload.
3. In the repository root choose **Add file → Create new file**. For the filename enter `.github/workflows/build.yml`. Open the matching file from the extracted ZIP in a text editor and paste its contents into GitHub. Commit it to the default branch.
4. Open **Actions → Build mod** and select the latest run. When it shows a green check, download **legacy-inventory-highlights-1.21.11** under **Artifacts**. Extract that ZIP to get the installable JAR.

If you already pushed the whole project with Git, the included workflow runs on each push. For a local build, use Java 21 and run `gradlew.bat build` on Windows or `bash gradlew build` on Linux or macOS. The finished JAR is in `build/libs`.
