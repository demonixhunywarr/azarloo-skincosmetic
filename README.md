# Skin Cosmetics (Fabric, Minecraft 1.21 / 1.21.1)

Status: not compiled or tested in game yet.

## Get the .jar
**On GitHub (nothing to install)**
1. Make a new repository on github.com.
2. Upload everything in this folder, including the hidden `.github` folder.
3. Open the Actions tab, run "Build mod", wait for the green tick.
4. Download `skincosmetics-jar` from the run page and unzip it.
If uploading skips `.github`, choose Add file > Create new file, name it `.github/workflows/build.yml` and paste the file's text.

**On your PC:** install JDK 21 and Gradle 8.11+, then run `gradle build` here. The jar is in `build/libs`.

## Install
Put these in your `mods` folder: the jar (not the `-sources` one), Fabric API, and ukulib for 1.21.1.

## Use
Press **O** in game, or open the mod from ukulib's mod list.
Only you see your cosmetics. Settings are saved in `config/skincosmetics.toml`.
