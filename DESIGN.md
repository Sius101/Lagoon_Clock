# LAGOON 1.3.0 · Life Between the Hands

De palmschaduw volgt de lokale tijd. De vier stukken hout bewegen van binnen naar buiten, elk 6° in 3,5 s. Het hout bepaalt de taak. Het dier bepaalt de lichaamsvorm, kleur en zwemslag. De eigenaar wisselt met de minuut. Het schema herhaalt zich na twaalf minuten, de wijzer draait verder.

## Regie

Hout 0–3 ligt op 140, 230, 320 en 410 scène-eenheden. De kolommen geven de eigenaren in die volgorde. T is trekken, D is duwen. De duur is de vrije tijd per dier sinds de vorige vrijgave, in seconden. N is Nessie. De activiteiten beschrijven de geplande beweging, ook wanneer een reactie in beeld minder duidelijk is.

| Minuut | Hout 0–3 | Techniek | Vrij A / B / C / N | Activiteit en zone | Nessie |
|---:|:---:|:---:|:---|:---|:---|
| 0 | ABCN | TDDD | 56,5 / 56,5 / 56,5 / 56,5 | A remt, B snijdt af bij de binnenbocht | Bewaker |
| 1 | BACN | DDDD | 61,5 / 51,5 / 56,5 / 56,5 | C nadert N, A buigt naar open water | Bewoner |
| 2 | BACN | DDDD | 56,5 / 56,5 / 56,5 / 56,5 | A loopt uit naar de overkant, B keert bij het eiland | Ontdekker |
| 3 | ABCN | TDDD | 51,5 / 61,5 / 56,5 / 56,5 | A remt, B snijdt af bij de binnenbocht | Bewaker |
| 4 | ABCN | DDDD | 56,5 / 56,5 / 56,5 / 56,5 | C nadert N, B buigt naar open water | Bewoner |
| 5 | ACBN | DDDD | 56,5 / 61,5 / 51,5 / 56,5 | C loopt uit naar de overkant, A keert bij het eiland | Ontdekker |
| 6 | ACBN | TDDD | 56,5 / 56,5 / 56,5 / 56,5 | A remt, C snijdt af bij de binnenbocht | Bewaker |
| 7 | ABCN | DDDD | 56,5 / 51,5 / 61,5 / 56,5 | C nadert N, B buigt naar open water | Bewoner |
| 8 | ABCN | DDDD | 56,5 / 56,5 / 56,5 / 56,5 | B loopt uit naar de overkant, A keert bij het eiland | Ontdekker |
| 9 | BACN | TDDD | 61,5 / 51,5 / 56,5 / 56,5 | B remt, A snijdt af bij de binnenbocht | Bewaker |
| 10 | BACN | DDDD | 56,5 / 56,5 / 56,5 / 56,5 | C nadert N, A buigt naar open water | Bewoner |
| 11 | ABCN | DDDD | 51,5 / 61,5 / 56,5 / 56,5 | B loopt uit naar de overkant, A keert bij het eiland | Ontdekker |

Dezelfde scène wisselt van deelnemers. In minuut 8 volgt B een bredere aanloop naar de overkant. De rijen 1, 3, 5, 7, 9 en 11 wisselen twee aangrenzende eigenaren. Het eerste hout krijgt A of B, het tweede alle drie de dolfijnen, het derde B of C. Nessie blijft buiten.

## Beweging

De knopen staan in het kader van de volgende wijzerstand. De oorsprong is het eiland en de positieve x-as wijst in de richting van de minuutstap. De eerste en laatste posities volgen uit de concrete houtflanken. Een kubische Hermite-interpolatie gebruikt de tijd tussen de knopen. Een wissel verschuift het vertrekmoment met vijf seconden. De afwijking loopt terug tot nul bij seconde 8. De dieren nemen de bocht met een vertraagde lichaamsrichting. De diepte volgt per scène vloeiend geïnterpoleerde sleutelpunten. Na loslaten neemt de snuit eerst afstand van het hout.

De korte bocht bij (166, −9) in minuut 0 leidt naar een nadering van rechts. In minuut 1 kruisen de banen van de bezoeker en het binnenste dier op verschillende dieptes. De bezoeker wendt bij (139, −120) naar Nessie, die rond (142, −201) vertraagt en de hals buigt. De bezoeker zet een extra staartbeweging in en trekt naar links. De Bewaker vertraagt tussen 16 en 26 s in de buurt van (185, −219). De Ontdekker komt verder in het open water bij (265, −126). De andere dolfijn maakt daar ruimte met een lange uitloop via de zuidkant.

## Klok en contact

De taken lopen van 41 tot 44,5, 46 tot 49,5, 51 tot 54,5 en 56 tot 59,5 s. De start hoort bij de taak, het eindpunt bij de volgende vrije route. Dezelfde smoothstep stuurt de houtpositie en de snuit. De hoek van het hout bevat een kleine draaiing rond zijn eigen midden. De randpositie volgt die draaiing. Een duw gebruikt de achterflank en een trek de voorflank. Tijdens de trek staat de dolfijn schuin naar het hout met een hoek van 2,77 rad ten opzichte van de bewegingsrichting. Hij verplaatst zich achterwaarts met de plank. De beweging van de binnenste plank bedraagt circa 14,7 eenheden.

De trek is beperkt tot hout 0. De staartvariant is na proeven met hout 1 verwijderd wegens onvoldoende ruimte tijdens het vertrek. Nessie duwt altijd met de kop. Er is geen aparte onderwaterduw. De klok is stateloos en gebruikt de werkelijke tijd bij elke tekening, ook na een sprong. De renderer gebruikt dezelfde taakindeling voor de rimpel. De bestaande Canvas-lagen, landschapsassets en 30 fps-regeling zijn behouden.
