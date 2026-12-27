# LAGOON · The Living Lake

Installeer [LAGOON-v1.4.0.apk](https://github.com/Sius101/Lagoon_Clock-releases/releases/download/v1.4.0/LAGOON-v1.4.0.apk) (privé, GitHub-login vereist) op Android 8 of hoger. Geef de bestandsapp zo nodig tijdelijk toestemming voor installatie. Open LAGOON, bekijk Volledig scherm en kies Live achtergrond instellen. Selecteer in Android de gewenste bestemming.

De palmschaduw volgt het uur inclusief minuten en seconden. De vier stukken drijfhout wijzen de minuut aan. Vanaf seconde 41 verplaatsen de drie dolfijnen en Nessie ze één voor één. De ondertekende testversie kan v1.3 bijwerken. De [oudere APK’s](https://github.com/Sius101/Lagoon_Clock-releases/releases) blijven beschikbaar.

Hoogte verplaatst het landschap omlaag als je naar rechts schuift. Schaal vergroot het geheel. De instellingen worden direct opgeslagen. Gebruik bij overlap een kleine systeemklok en verplaats pictogrammen. De grote Android-klok kan het hele meer bedekken.

De testbeelden, opnamen en het routeoverzicht staan bij de [testrelease](https://github.com/Sius101/Lagoon_Clock-releases/releases/tag/v1.4.0). Het programma herhaalt zich elke twee uur. De testversie bevat vissen, vogelschaduwen en een waarneming van Nessie. De dieren wisselen van taak en de dolfijnen kunnen het binnenste hout ook trekken. Zie FINAL_REVIEW.md voor de meetresultaten en open punten.

## Bouwen

Gebruik JDK 17, Android SDK 36 en build-tools 36.0.0. Stel ANDROID_HOME in of maak local.properties met sdk.dir. De Gradle-wrapper haalt de afhankelijkheden bij de eerste build op. Bewaar lagoon.p12 lokaal voor updates. Alleen bij een nieuwe installatie zonder bestaande sleutel maak je een sleutel met

```
keytool -genkeypair -alias lagoon -keystore lagoon.p12 -storepass lagoon-local -keyalg RSA -keysize 2048 -validity 10000 -dname CN=Lagoon
.\gradlew.bat assembleDebug assembleRelease testDebugUnitTest lintDebug
```

De ondertekende APK staat in app/build/outputs/apk/release. De lokale sleutel is bedoeld voor persoonlijk gebruik. Een andere sleutel vereist een nieuwe installatie.

De PNG's zijn gebundeld. Voer vanuit de projectmap java Art.java uit om ze met de vaste seed opnieuw te maken. Dit overschrijft de eigen artworkbestanden.

## Testpreview

Installeer de debugbuild via TestLab Clean. Start de activiteit op de geselecteerde emulator met bijvoorbeeld

```
adb -s emulator-5568 shell am start -n nl.lagoon/.MainActivity --ef time 58 --ef rate 0
```

Vervang het serienummer door dat van de geverifieerde Clean-sessie. Time is het aantal seconden na middernacht. Rate 0 bevriest de scène, 1 loopt normaal en 4 versnelt. Open Volledig scherm voor dezelfde testtijd. Sluit de activiteit met Terug voor een nieuwe start. De wallpaper en releasebuild volgen altijd lokale tijd.
