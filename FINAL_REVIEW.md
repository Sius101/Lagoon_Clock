# LAGOON 1.2.0 · testversie

Lokale v1.1 als basis. APK SHA-256 D55B1FD006EFD85CF1658AC1FA862141DB666220F1141180596A985279BDC2FE. De ondertekening is gelijk aan v1.1. Debug en release gebouwd met JDK 17. Zeven JUnit-tests geslaagd. Lint 0 fouten, 5 waarschuwingen voor SDK, backup, icoon en View-constructor.

## P0 · klok en geometrie

De tests controleren lokale tijd, kwartieren, 59→00, middernacht, tijdsprongen, contact op de meedraaiende houtflank en de vier afzonderlijke taken. De duwen starten op 41, 46, 51 en 56 s, duren 3,5 s en laten de andere ankers ongemoeid. De hout-PNG's uit v1.1 hebben een gemeten flankafwijking van maximaal 0,25 scène-eenheid. De vier contactbeelden tonen de snuit tegen de flank.

De volledige uurcyclus is per 100 ms gemeten, met 10 ms rond de taken en overgangen in minuten 0–5, 11, 12, 59 en 1439. De onafhankelijke geometriecontrole met Art.shore, 11 lichaamsmonsters per dier en benaderde vin- en staartmarges vond minimaal 34,2 eenheden tot de oever en 25,2 tot de veiligheidsradius 70 rond het eiland. Geen overlap van de geteste lichamen op vergelijkbare diepte of ondiepe doorgang door ander hout. De controles zijn steekproeven, geen wiskundig bewijs voor de volledige silhouetten. De test op aansluitingen gebruikt stappen van 10 ms en vergelijkt de eenzijdige verplaatsingen. De animatie volgt direct de tijdbron bij een sprong.

## P1 · beweging en beeld

Het schema staat in DESIGN.md. De routeplot toont de snuitposities per klokminuut met markeringen om de 5 s. Geel is A, blauw B, koraal C en groen Nessie. De hoekmeting gebruikt de 56,5 s tussen individuele duwen. De kolommen geven de som van de absolute nettohoeken en de totale afgelegde hoek inclusief omkeren.

| Dier | Netto < 270° | Totaal < 270° | Netto | Afgelegd |
| --- | ---: | ---: | ---: | ---: |
| A | 3/12 | 0/12 | 3240° | 4182,2° |
| B | 2/12 | 0/12 | 3600° | 4208,2° |
| C | 9/12 | 4/12 | 1080° | 3544,3° |
| Nessie | 12/12 | 12/12 | 0° | 1597,4° |
| Totaal | 26/48 | 16/48 | 7920° | 13532,1° |

De globale grens van 24 is gehaald. A en B missen het individuele doel van zes lokale routes en hebben nog te veel volledige omlopen. De kortere alternatieven leverden scherpe draaiingen of overlap op. Voor de testversie zijn de ruimere bogen gekozen. De twee varianten per activiteit delen vaak dezelfde ankers. De artistieke vrijgave blijft open.

## Beeldcontrole

De normale debugopnamen gebruiken de definitieve renderer. Opeenvolgende beelden zijn op telefoonformaat beoordeeld, met korte reeksen om de seconde. Dit toont de beweging en de timing van de reacties. De precieze vloeiendheid tussen die monsters blijft een toestelproef.

- final.mp4 00:06–00:13. De twee dolfijnen komen rechts samen, terwijl Nessie onder de buitenste tak wegduikt. De houtlijn blijft goed leesbaar.
- 00:31–00:38. Rustig glijden met verschillende onderlinge afstand. De dieptewissel houdt Nessie zichtbaar, maar het silhouet bij de schaduw verliest contrast.
- 01:14–01:21. C draait naar Nessie. De hals buigt daarna en C wijkt naar links uit. In de eerste proef was dit vooral een passage. De herhaalde opname in nessie-change.mp4 toont links de eerste versie en rechts de herziene beweging.
- 01:20–01:27. Het afremmen en de reactie zijn beter herkenbaar. De langzame halsbeweging valt op de telefoon minder op dan de koerswijziging.
- 02:10–02:28. A en B zwemmen kort samen en lopen uit elkaar. De reactie oogt hier meer als samen zwemmen dan als een spelletje. De achtervolging bij 00:08–00:24 blijft te dicht bij parallel zwemmen.
- compare.mp4 toont v1.1 links en v1.2 rechts bij dezelfde testtijd en schaal, rond 10:00:05. De dieren zijn beter zichtbaar en de grote bewoner blijft dichter bij de oever. De eerste iteratie had te veel overlap bij het hout. De diepte van de kruisingen is aangepast en de volledige reeks opnieuw opgenomen.
- surface.mp4 00:08–00:16. Nessie komt omhoog, met een kleine uitdovende rimpel. De hals is zichtbaar, het wateraccent is subtiel. Rond 01:22–01:30 naderen A en C elkaar links van het eiland. In de eerste versie hielden ze meer afstand. Na de verplaatsing is de ontmoeting zichtbaar, maar de palmschaduw maakt de reactie moeilijk te volgen. Een zelfstandig herkenbaar verstopspel blijft open.
- under.mp4 00:14–00:29. C duikt aan de rechterkant van het hout, verdwijnt even achter de tak en zwemt links verder. De rij blijft stil.
- formation.mp4 00:11–00:18. De drie dolfijnen komen samen aan de onderzijde, met een kleine vertraging bij de buitenste. De spreiding is daarna zichtbaar.
- Het schema bevat tien sociale momenten, inclusief de twee zeldzame accenten, maar acht overtuigende sociale reacties zijn visueel niet aangetoond. De herhalingen van de activiteiten zijn via het model beoordeeld. De opnamen tonen voorbeelden, geen volledige 12 minuten op normale snelheid.

P2 en P3 zijn weggelaten. De bestaande hout- en landschapsassets zijn behouden.

## Android en cadans

TestLab-S25-Clean, Android 16, 1080 × 2340. De debugpreview telt 5.406 intervallen over 180,21 s. Gemiddeld 30,00 fps, mediaan 33,33 ms, p95 34,98 ms, maximum 68,68 ms en twee intervallen boven 50 ms. De video telt 5.357 beelden in 178 s. De vergelijkbare v1.1-preview haalde 30,00 fps, mediaan 33,32 ms en p95 34,64 ms. De kortere duikopname had een uitschieter van 122,73 ms. Het betreft tekenintervallen, geen fysieke schermpresentatie.

De actieve wallpaper telde 3.803 intervallen over 126,76 s, gemiddeld 30,00 fps, mediaan 33,34 ms, p95 35,16 ms, maximum 46,01 ms. Bij twee slaaptests bleven de tellers op 50 en 3886 staan. Na hervatting volgden de actuele frames 51 en 3887 binnen 16 en 38 ms. De meetlogs zijn lokaal opgeslagen onder work/v12.

Via de Android-picker zijn beide bestemmingen toegewezen. De ondertekende APK is via TestLab geïnstalleerd als update van de debugbuild. De wallpaper bleef actief. De releasepreview volgde de lokale tijd ondanks een vaste testtijd in de startopdracht. Het startscherm, de instelpreview en de fullscreenpreview zijn gecontroleerd. De launchericonen kunnen de wijzer overlappen. Het vergrendelscherm stond uit op de emulator. De kleine systeemklok, meldingen, fysieke Galaxy S25, One UI en batterijverbruik blijven open.
