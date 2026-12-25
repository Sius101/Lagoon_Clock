# LAGOON 1.1.0 · testversie

TestLab-S25-Clean, Android 16, 1080 × 2340. De zelfstandige app nl.lagoon behoudt de lokale sleutel. Debug en release gebouwd, 4 JUnit-tests geslaagd, lint 0 fouten en 5 waarschuwingen (SDK, backup, icoon en View-constructor). APK SHA-256 E294830AB9F84783EFD146768E0E849715E6AB61DBC63DF5A7395592AACAB85E.

## Functie

De kloktests controleren kwartieren, tijdsprongen, 59→00, middag, middernacht en de afzonderlijke duwen. De volledige tweeminutenlus is op vier posities per 10 ms bemonsterd, inclusief benaderde lichaamsruimte, richting en continuïteit. De contacttest draait de snuit terug naar de lokale houtcoördinaten. Een aparte controle van de vier PNG's vond de zichtbare flank op 11,75, 12,75, 15,75 en 14,75 eenheden, telkens 0,25 van het modelpunt. De buitenste tip blijft binnen 455 eenheden. De lichaamsmarges zijn benaderingen.

## Beeld

De vergelijking in dist/v1.1 toont v1.0 links, v1.1 rechts. De houtlijn is langer zichtbaar dan de vier stippen en blijft leesbaar bij overlap. De actieve tak draait mee met de snuit. De dieren duiken na het duwen. De paren zwemmen naast elkaar en splitsen. De bodem blijft vast terwijl lichtpatronen lokaal vervormen. De schaduw heeft een aparte zachte kruin. De open glooiing onderaan en steenrijke oever links doorbreken de krans.

De screenshots tonen 10:10:12, 03:15:12, de vier duwen op seconde 43, 48, 53 en 58, de minuutgrens en een tweede zwemgroep. De opname cycle.mp4 komt uit de definitieve debugrenderer op normale snelheid. Ik heb de twee minuten steekproefsgewijs om de drie seconden bekeken en de contactbeelden afzonderlijk gecontroleerd. De diepste dieren zijn tijdelijk moeilijker zichtbaar.

## Cadans en apparaat

De preview telde 3.805 intervallen over 126,86 s, gemiddeld 29,99 fps. Mediaan 33,35 ms, p95 34,81 ms, één interval boven 50 ms. De video telt 3.769 beelden in 125,01 s. Android gfxinfo markeerde in een vroege steekproef 92% als janky. De gemeten tekenintervallen tonen een stabielere cadans dan die classificatie suggereert. Het zijn geen metingen van fysieke schermpresentatie.

De actieve wallpaper telde 4.038 intervallen over 134,59 s, gemiddeld 30,00 fps. Mediaan 33,36 ms, p95 34,89 ms, maximum 41,79 ms. Bij een tweede slaaptest bleef de teller 11,62 s op 4.123 staan. Frame 4.124 volgde 39 ms na zichtbaar worden.

De Android-picker registreerde beide bestemmingen. De ondertekende APK is via TestLab geïnstalleerd als update van de debugbuild. De wallpaper bleef actief. De releasepreview volgde de lokale tijd ondanks een vaste testtijd in de startopdracht. Bij slaap stopte de wallpaperteller op 51. Na hervatting verscheen frame 52 binnen 12 ms met de actuele tijd. De launchericonen kunnen de wijzer bedekken. Het vergrendelscherm was uitgeschakeld op Clean. De kleine systeemklok, meldingen, fysieke S25, One UI en batterijverbruik blijven open.
