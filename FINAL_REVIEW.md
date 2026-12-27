# LAGOON 1.4.0 · Little Wonders

**Testversie. Artistieke vrijgave open.** Het model van de uitgeleverde versie doorstaat de gemeten klok- en geometriecontroles. De technische controles zijn geslaagd binnen de gemeten condities. De contourproef blijft een benadering. De volledige opdracht is niet gehaald.

## Klok en model

De oorspronkelijke tien tests zijn opnieuw uitgevoerd op de lokale v1.3. De bronreferentie en APK staan in work/v14/base. V1.4 heeft elf geslaagde tests, inclusief de nieuwe controle van gebeurtenistijden en directe seek. De oude tests zijn aangepast aan de 120 minuten, de 39 trekbewegingen, de werkelijke eilandmarge en de nieuwe hoekbudgetten. De afzonderlijke klokstappen, eigenaarwissels, flanken, lokale tijd en aansluitingen zijn gecontroleerd. De negatieve vertrektijd van minuut 0 is rechtstreeks bemonsterd. De eerdere fout met 72° aan de cyclusgrens is daarmee vermeden.

De modelcontrole omvat 493.734 tijdstippen, vier cycli bij 100 ms en 34 minuten bij 10 ms rond kritieke overgangen en extra yawfasen. De kleinste gemeten marge tot de oever is 26,47 eenheden en tot de eilandgrens van 70 is die 6,23. De visgroep blijft in het water. Er zijn geen treffers tegen de houtvakken bij diepte onder 0,32 en geen overlap van de geteste lichaamskernen bij minder dan 0,32 diepteverschil. De controle gebruikt elf monsters per dier, een benadering van de vinnen en staart voor de watergrens en de verplaatste Nessiekop. De houtvakken zijn benaderingen van de PNG's. De toets bewijst geen volledige pixelvrije scheiding van alle vinnen, schaduwen en staarten. De maximale gemeten draai per 30Hz-stap is 8,63°. De aanvullende 10ms-controle van de aansluitingen gaf geen overschrijdingen.

## P1a · vrije beweging

De 12 intervallen van v1.3 zijn vergeleken met 120 werkelijke intervallen van v1.4. De hoekmeting gebruikt de snuit en de werkelijke vrijgave en aankomst. De percentages gebruiken de klokfase 0–40 s, inclusief transit.

| Dier | Kort <270° | Netto ≥330° | Wijzerhelft v1.3 → v1.4 | Diep v1.3 → v1.4 | Gemiddelde afstand per interval |
|---|---:|---:|---:|---:|---:|
| A | 64 | 11 | 82,79 → 74,57% | 33,92 → 27,83% | 982,5 |
| B | 60 | 21 | 75,27 → 74,77% | 25,27 → 25,27% | 1125,2 |
| C | 80 | 30 | 92,27 → 83,06% | 11,85 → 12,23% | 1351,7 |
| N | 120 | 0 | 100 → 100% | 48,33 → 48,33% | 998,7 |

Het globale hoekbudget is gehaald. In blok 0 heeft A slechts vijf korte intervallen. Het gemiddelde van de drie dolfijnen in de wijzerhelft is 77,47% tegenover 83,44% in v1.3. Het doel van circa 70% blijft open. Het diepteaandeel is gemiddeld 21,78% tegenover 23,68%. De reguliere minuten halen 74,52 / 74,91 / 83,65% in de wijzerhelft en de bijzondere minuten 74,80 / 74,17 / 80,44%. De uitloop van de lange boog en de rustige binnenpassage zijn zichtbaar verschillend. In minuut 0 zwemmen A en B naast elkaar in de zuidhelft. In minuut 5 versnelt C van circa 25 naar 37 eenheden/s. De bredere beweging is nog te vaak een omloop. De drie oorspronkelijke Nessiepatronen blijven sterk herhaald. De zes families, vier zones, persoonsregie en afzonderlijke sociale reacties zijn niet volledig aangetoond.

## P1b–e · gebeurtenissen

**P1b open.** De eerste pass bereikte het volgende strand. In de beelden viel de ontvanger deels samen met Nessie. Bij uitbreiding waren er meerdere oever-, hout- en lichaamsconflicten. De keten sloot niet veilig. De APK bevat geen bal.

**P1c gedeeltelijk.** De school splitst en verzamelt zich. De eerste beelden waren te donker. De aangepaste visjes hebben een duidelijker rand en waaieren eerder uit. De dolfijn komt in minuut 5 binnen circa 44 eenheden van het groepscentrum. De andere passages verschillen in afstand. De vogelschaduwen zijn zacht en moeilijk te onderscheiden. De kanteling van de dolfijn is onvoldoende als bewijs van een gerichte reactie.

**P1d open.** De afzonderlijke taxiproef kwam bij de uitweg en de terugvaart in conflict met het eiland, de dieren en het hout. De proef miste tot 46,41 eenheden eilandmarge. De ritten en bezoeker zijn weggelaten.

**P1e gedeeltelijk.** In de opnamen van minuten 19 en 45 verschijnt de foto op beide zijden van de klokcyclus. De foto stond eerst over de begroeiing. Na de revisie verschijnt hij lager. De koplaag is aanwezig. De hoogtewerking en de flitsen zijn op kleine schaal subtiel. De herkenning zonder aanwijzingen blijft open.

## Android

Debug en release gebouwd met JDK 17. Lint meldt nul fouten en vijf waarschuwingen. APK 1.4.0, versiecode 5. SHA-256 ff3806b04ceaa75dd973a540e70e239c0ff679919168b4592b459f6cb6254541. Het certificaat is gelijk aan v1.3, SHA-256 f972d3414100e38da8e2011a2a3628c5927923eefebd59d0416d207c5bc2c1bd.

TestLab S25 Clean, Android 16. De preview is gemeten via tekenintervallen zonder opname. Tijdens de reguliere fase waren er 935 intervallen over 32,16 s, gemiddeld 29,07 fps, mediaan 33,32 ms, p95 40,80 ms, maximum 150,62 ms en 28 boven 50 ms. De visgroep gaf 805 intervallen over 27,62 s, gemiddeld 29,15 fps, mediaan 33,30 ms, p95 40,72 ms, maximum 215,16 ms en 22 boven 50 ms. De eerste p95 ligt boven de streefgrens van 10% ten opzichte van de vroegere v1.3-preview van 34,98 ms. De opnamen zelf waren trager, circa 22 fps. De metingen zeggen niets over de fysieke schermpresentatie. De wallpaper gebruikt bij voorkeur hardware-Canvas met softwarefallback. De gebruikte tak is niet apart gelogd. De geheugenmeting van het proces gaf 108735 KiB PSS.

Na de herstart gaf de preview zonder opname bij de visgroep 29,99 fps over 27,01 s, mediaan 33,32 ms, p95 34,57 ms, maximum 51,69 ms en één interval boven 50 ms. Bij de rustige proef waren het 29,98 fps over 26,82 s, mediaan 33,34 ms, p95 34,46 ms, maximum 57,30 ms en één interval boven 50 ms. Beide herhaalmetingen vallen binnen de streefgrens.

De eerste wallpapermeting gaf 1848 intervallen over 71 s, gemiddeld 26,03 fps, mediaan 33,77 ms, p95 63,22 ms, maximum 783,14 ms en 137 intervallen boven 50 ms. Na een herstart van de emulator en herinstallatie gaf dezelfde debugbuild 1652 intervallen over 55,06 s, gemiddeld 30,00 fps, mediaan 33,33 ms, p95 34,87 ms, maximum 37,36 ms en geen interval boven 50 ms. De belasting van de testomgeving heeft dus invloed op de meting. De slaaptest stopte op frame 80 en hervatte met frame 81 en actuele tijd. Bij de eerdere meting stopte de teller op 30 en 1910 en hervatte op 31 en 1911.

De Android-kiezer registreerde beide bestemmingen. De upgrade van de debugbuild naar de ondertekende APK behield de actieve wallpaper bij de eerste twee installaties. Bij de laatste keer herstelde Android de standaardachtergrond. LAGOON is opnieuw ingesteld en beide bestemmingen zijn gecontroleerd. De emulator blokkeerde een poging om na de herstart eerst v1.3 te installeren vanwege de lagere versiecode. De directe upgrade vanaf v1.3 is daardoor niet getest. De lokale oudere APK's zijn behouden. Het vergrendelscherm stond uit. De fysieke S25, One UI, overlays, batterijverbruik en de schaal- en hoogtevarianten blijven open. De beeldcontrole is uitgevoerd met normale opnamen en opeenvolgende frames. De onafhankelijke kijkproef blijft open. Zie dist/v1.4/BEWIJS.md voor de opnamen en dist/v1.4/programma.csv voor de hele cyclus.
