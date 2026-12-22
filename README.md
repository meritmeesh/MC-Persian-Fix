# Minecraft Persian Fix
This is fabric mod to fix Minecraft's horrible rendering of the Perso-Arabic additional letters' shaping.
## The issue
On vanilla Minecraft, the letters:
<ul dir="ltr">
    <li> ی </li>
    <li> پ </li>
    <li> ژ </li>
    <li> ک </li>
    <li> گ </li>
    <li> چ </li>
</ul>
appear disjointed and do not respect their contextual forms as shown below:

![پیکربندی appears as پ‌ی‌ک‌ـربند‌ی](/assets/broken.png)

After applying the mod it should appear like:

![it now appears correctly](/assets/fixed.png)

# How to install
## Manual
1. Install <a href="https://docs.fabricmc.net/players/installing-fabric">Fabric Loader</a> for Minecraft Java Edition 26.3.
2. Install <a href="https://modrinth.com/mod/fabric-api">Fabric API</a> if it is not already installed.
3. Download the latest <a href="https://github.com/meritmeesh/MC-Persian-Fix/releases">release</a> JAR.
4. Place the JAR in your Minecraft instance's mods folder.
   <ul>
       <li>
           on Linux: ~/.minecraft/mods
       </li>
       <li>
           on Windows: %appdata%\.minecraft\mods
       </li>
   </ul>
5. Launch Minecraft.

## Prism Launcher

1. Select your Minecraft instance.
2. Click "Edit".
3. Go to the "Mods" tab.
4. Click "Add File".
5. Select the downloaded JAR file.
6. Launch your instance.

# Known Issues
<ul>
<li> Some strings may appear completely disjointed (render in isolated form). </li>
<li> Some letters display incorrectly such as:
    <ul dir=ltr>
    <li> گ as ک </li>
    <li> ـک as ـك </li>
    </ul>
</li>
<li> Font compatibility and glyph coverage may affect rendering.
