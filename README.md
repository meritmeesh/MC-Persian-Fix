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