# TaCZ Blind Fire (Forge 1.20.1, TaCZ 1.2.0 hotfix 2)

Press **B** (rebindable, "TaCZ Blind Fire" category) while holding a TaCZ gun to raise it above your head.
Fire with your normal TaCZ fire button (hip fire needs no aiming). Other players see the pose.
The stance drops if you swap off the gun, swim, glide, die, and you can't sprint while in it.

## Build
Needs JDK 17 and internet access (downloads Forge/Gradle deps).

    gradle wrapper --gradle-version 8.1.1     # once, if you have Gradle installed
    ./gradlew build                           # Windows: gradlew.bat build

The jar is created at `build/libs/blindfire-tacz-1.20.1-1.0.0.jar`. Put it in `mods/` with TaCZ.

No Gradle? Download the Forge 1.20.1-47.2.0 MDK, copy this project's `src/` and `build.gradle` over it.

## Tuning the look
- Arm angles: `mixin/PlayerModelMixin.java` (xRot -3.14 = straight up).
- First-person gun lift: `FP_X/FP_Y/FP_Z` in `ClientForgeEvents.java`.

## Build without installing anything (GitHub)
1. Create a free GitHub repo and upload everything in this folder (keep the `.github` folder).
2. Open the **Actions** tab -> "Build jar" run -> download the **blindfire-jar** artifact.
3. The jar inside goes in your `mods/` folder with TaCZ.
