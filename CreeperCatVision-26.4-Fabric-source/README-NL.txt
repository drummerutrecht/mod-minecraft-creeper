CreeperCatVision — bronproject voor Minecraft Java 26.4 + Fabric

Wat deze mod probeert te doen
- Creepers krijgen een extra vluchtdoel dat alleen Cat-entiteiten detecteert.
- Het bereik van dat extra doel is 16 blokken.
- Er wordt geen speler-doel of spelersdetectie aangepast.
- De vanilla AI blijft verder bestaan.

BELANGRIJK
Dit is het bronproject, niet een reeds gebouwde of getestte .jar.
Ik kon het in deze omgeving niet compileren tegen de Minecraft 26.4-artifacts.
Minecraft 26.4 gebruikt nieuwe/gewijzigde gamecode; controleer daarom eerst of de
Mixin en de imports nog overeenkomen met de officiële 26.4 mappings. Als Gradle
een fout meldt, stuur dan de volledige foutmelding.

Benodigd
- Java JDK 25
- Gradle 9.8
- Fabric Loader 0.20.1
- Minecraft 26.4

Bouwen
1. Pak de ZIP uit.
2. Open een terminal in de map CreeperCatVision.
3. Controleer `java -version` (moet 25 tonen).
4. Voer uit: gradle build
5. Als de build slaagt, staat de mod-JAR in build/libs/.

Installeren
Plaats de gebouwde creeper-cat-vision-1.0.0.jar in de mods-map van je Fabric-profiel.
Maak eerst een back-up van je wereld.

Technische kanttekening
Deze implementatie voegt een extra AvoidEntityGoal toe aan creepers. Omdat de
Minecraft 26.4-code recent is gewijzigd en dit project hier niet is gecompileerd
of in-game getest, kan een kleine aanpassing aan imports/API nodig zijn.
