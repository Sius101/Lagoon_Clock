# LAGOON 1.3.0 · Life Between the Hands

**Technische GO voor de geteste model- en emulatorcondities. Artistiek CONDITIONAL GO voor een gebruikersproef.** De APK is een testversie. De variabele taakverdeling en de hoekdoelen zijn gehaald. De staartduw, de spreiding van de trek over twee houtstukken en acht overtuigende sociale reacties zijn open.

## P0 · klok, model en contact

De lokale v1.2 is bewaard in work/v13, inclusief de oorspronkelijke APK met SHA-256 D55B1FD006EFD85CF1658AC1FA862141DB666220F1141180596A985279BDC2FE. De zeven oorspronkelijke tests slaagden op de baseline. Op v1.3 slagen alle tien tests. De zeven regressies omvatten lokale tijd, afzonderlijke transfers, lichaamsmarges en continuïteit, aansluitingen, gedeeld water, directe seek en hoekbudget. De drie extra tests controleren taakpermutaties en reistijd, trekcontact en monotone progressie over het uur, en de gemeten PNG-flanken en trage bochten. De tests bestrijken negatieve tijden, 59→00, de programmaovergang en middernacht. De pose wordt rechtstreeks berekend. Een externe tijdsprong wordt als nieuwe lokale tijd behandeld. Een echte zomertijdwissel is niet op het toestel gesimuleerd.

De controle over 148.365 tijdstippen gebruikt stappen van 100 ms voor een uur en drie extra twaalfminutenblokken op andere daguren. Stappen van 10 ms bestrijken minuten 0–12, 59 en 1439, telkens vanaf een halve seconde voor de minuut. Het model gebruikt de actuele yaw en de vier afzonderlijke houtstanden. De controle gebruikt elf monsters per lichaam, benaderde vin- en staartmarges aan de oever en de werkelijke Art.shore. De kleinste afstand tot de oever bedraagt 26,47 scène-eenheden, tot de eilandmarge van 70 bedraagt die 19,94. Er zijn geen treffers tegen de houtvakken bij diepte onder 0,32 en geen kruisende lichaamskernen bij een diepteverschil onder 0,32. De snuit mag de actieve flank raken. De controle telt de exacte rand als grens, met een numerieke tolerantie van 0,0000001. De flankmeting gebruikt pixelrij 168 van de vier hout-PNG's. De gecontroleerde begin- en eindposities sluiten aan op de echte eigenaar. De tests op 10 ms toetsen de eenzijdige verplaatsingen met een grens van 0,04 scène-eenheden.

Een extra controle na de eerste opname vond dat de snuit bij het loszwemmen kort in de flank kon teruglopen. De definitieve versie maakt eerst ruimte aan de zijde van het contact en duikt daarna onder het hout. De marge is opnieuw gemeten. De controles blijven discrete steekproeven met een benaderde lichaamsvorm. Ze bewijzen geen pixelvrije scheiding van iedere vin, schaduw of staart bij elke yawfase. De maximale gemeten draai per 100 ms is circa 0,18 rad bij de uitloop na een trek. De snelste draai blijft een aandachtspunt voor de gebruikersproef.

## P1a · vrije choreografie

De snuit is in beide versies het referentiepunt. De meting telt elke hoekstap rond het eiland, met afzonderlijke sommen voor de getekende en absolute hoek. Het interval loopt van de vorige eigen vrijgave tot de nieuwe eigen taak. De volledige cijfers en de aparte diagnose van 0–40 s staan in dist/v1.3/hoeken.csv.

| Dier | Totaal <270° v1.2 → v1.3 | Netto ≥330° v1.2 → v1.3 | Som totale hoek v1.2 → v1.3 |
|---|---:|---:|---:|
| A | 0 → 8 | 9 → 1 | 4182,2° → 3075,1° |
| B | 0 → 6 | 10 → 2 | 4208,2° → 3338,1° |
| C | 4 → 10 | 3 → 1 | 3544,3° → 3095,2° |
| Nessie | 12 → 12 | 0 → 0 | 1597,4° → 1842,6° |

In de eerste proef volgden de twee binnenste dieren te lang dezelfde bocht. In de revisie remt het binnenste dier eerder en draait het terug, terwijl de ander verder uitloopt. De vergelijking laat de afwijkende koers rechts van het eiland zien. Bij de ontmoeting vertraagt Nessie, buigt de hals en draait naar de bezoeker. De dolfijn glijdt daarna naar links. De Bewaker blijft ongeveer acht seconden in een klein gebied. De Ontdekker verlaat dat gebied richting open water. De drie families komen elk vier keer voor. De uitloop via de zuidkant zorgt voor contrast, maar keert ook meerdere keren terug. Het patroon van de drie hoofdscènes is nog herkenbaar.

De beelden ondersteunen een ontmoeting, een korte afbuiging en een uiteengaan. De aanzet tot achtervolging is minder overtuigend. In meerdere fragmenten lezen de dieren vooral als zelfstandige zwemmers. Acht afzonderlijke, duidelijke reacties zijn niet aangetoond. Ik heb opeenvolgende beelden uit normale opnamen op telefoonschaal beoordeeld. De precieze vloeiendheid en timing moeten nog op een fysiek scherm worden beoordeeld. P1a blijft artistiek open.

## P1b en P1c · taak en techniek

P1b gehaald. Drie permutaties, zes wisselingen, twee of drie radii per dolfijn en één eigenaar per slot. Bij de eerste wissel gaat B naar het binnenste stuk, A naar het tweede. In minuten 5 en 6 neemt C het tweede stuk over. De daadwerkelijke tijden staan in DESIGN.md.

P1c gedeeltelijk. A trekt in minuten 0, 3 en 6, B in minuut 9. De voorflank, de schuine lichaamshouding en de korte verplaatsing zijn in het beeld herkenbaar. De tweede houtradius ontbreekt. De staartproef met het tweede stuk gebruikte de getransformeerde staartpunt, een gestuurde slag en uitdrijven. De eerste variant raakte bij het uitlopen de houtcontour. Bij de correcties ontstonden krappe passages langs een ander dier en het eiland. Een variant sneed zelfs door de eilandmarge. De techniek is verwijderd. De gewone snuitduw is behouden. Een aparte onderwaterduw valt buiten de opdracht.

## Android en levering

Debug en release gebouwd met JDK 17. Lint meldt nul fouten en vijf waarschuwingen. APK 1.3.0, versiecode 4, SHA-256 49dfaa8126bac9fa8db17c23de9e7db1a1e33d85145253599a9bab855e89d063. De SHA-256 van het ondertekeningscertificaat is f972d3414100e38da8e2011a2a3628c5927923eefebd59d0416d207c5bc2c1bd, gelijk aan v1.2. De oudere APK's blijven beschikbaar.

TestLab S25 Clean, Android 16, 1080 × 2340. De uiteindelijke debugpreview met de aangepaste vrijgave had 3.821 gemeten intervallen over 127,40 s. Gemiddeld 29,99 fps, mediaan 33,33 ms, p95 35,98 ms, maximum 69,30 ms, twee intervallen boven 50 ms. De v1.2-preview haalde 30,00 fps en p95 34,98 ms. De opname van 125 s is opgeslagen als meer.mp4.

De actieve debugwallpaper is gemeten vóór de laatste correctie van de vrijgave. Over 127,22 s waren er 3.815 intervallen, gemiddeld 29,99 fps, mediaan 33,34 ms, p95 35,43 ms, maximum 105,53 ms, twee boven 50 ms. De v1.2-wallpaper haalde 30,00 fps en p95 35,16 ms. De cijfers geven tekenintervallen weer. De slaaptests stopten de teller op 51 en 3896. Na het ontwaken begonnen frames 52 en 3897 met de actuele tijd. De logs staan in work/v13.

De release is geïnstalleerd als update van de debugbuild. Android schakelde bij de update terug naar de standaardachtergrond. Na opnieuw selecteren in de picker registreerde Android beide bestemmingen en toonde het startscherm LAGOON. De releasepreview volgde de lokale tijd ondanks de opgegeven testtijd. De bestaande schaal- en hoogtebediening is behouden. De instellingen zijn niet afzonderlijk doorgemeten. Het vergrendelscherm stond uit op de emulator. De daadwerkelijke lockscreenweergave, fysieke S25, One UI, overlays en batterijverbruik blijven open. Zie dist/v1.3/BEWIJS.md voor de opnamen en tijdcodes.
