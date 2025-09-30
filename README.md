# Template Project for Making Minecraft Forge Mods in 1.20.1

This project serves as a template for my mods. On top of the forge mdk, I have included some Java classes that I personally find useful for modularizing the code and making development more streamlined.

Since I find it useful, the project by default also includes Jade as an optional dependency, for adding Jade compatibility.

## Getting Started

1. Clone or download this repository to your computer.
2. Open the template's root folder as a new project in IDEA. This is the folder that contains this README file and the gradlew executable.
3. In `rootFolder/gradle.properties`, change the following:
   - The `mod_id` field to `[modname]` (lowercase)
   - The `mod_name` field to `[ModName]` (Title Case)
   - The `mod_version` field to your chosen version number
   - The `mod_group_id` field to `net.[authorname].[modName]`
   - The `mod_authors` field to [Author Name]
   - The `mod_description` field to the description of the mod. (`\nAccepts multilines`)
4. For each of the following packages, right-click the package. Then go to `Refactor > Rename`, and change:
    - `hexagonelle` -> `[authorname]`
    - `examplemod` -> `[modname]`
5. Finally, change `rootFolder/src/net/[authorname]/[modname]/ExampleMod` to ...`[ModName]`.

## Testing the settings

1. Set the default JVM/JDK to Java 17: go to `File > Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JVM` and change the value to a valid Java 17 JVM.
2. Set the Project SDK to Java 17: Going to `File > Project Structure > Project SDK` and change the value to a valid Java 17 JVM.
3. Open the Gradle tab in IDEA and click the refresh button to reload the project.
4. In the Gradle tab, navigate to `Your Project > Tasks > forgegradle runs > runClient`. Check that the game starts correctly.
5. Iff you were able to run the game, your workspace should now be set up.

## Development Guide
