# LAGOON v1.4 · Kort ontwikkelrapport

**Resultaat** — De ondertekende Android-testversie werkt op de emulator. De artistieke vrijgave blijft open.

## Wat is gelukt?

- **Klok en taakverdeling.** De vier houtstukken verschuiven op tijd. De dieren wisselen van taak en de animatie pakt na het ontwaken de actuele tijd op.
- **Beweging.** Alle drie de dolfijnen halen de hoeknorm over de volledige cyclus. In de eerste minuut zwemmen twee dolfijnen samen aan de overkant van het meer.
- **Gebeurtenissen.** In twee uur zijn er tien visscènes, acht vogelpassages en vier Nessie-waarnemingen. De school splitst en verzamelt zich weer. De foto van Nessie verschijnt kort onder het meer.
- **Techniek.** Alle elf tests slagen. Lint meldt nul fouten en vijf waarschuwingen. Na herstart van de emulator haalden preview en wallpaper ongeveer 30 fps.

## Wat is nog niet gelukt en waarom?

| Onderdeel | Reden |
|---|---|
| Strandbal | De eerste pass lukte. Bij uitbreiding kwamen dieren te dicht bij de oever, het hout en elkaar. De volledige reeks is daarom uit de APK gelaten. |
| Dolfijnentaxi | Bij de terugvaart en het wegzwemmen kruiste de dolfijn de veiligheidsmarge rond het eiland. Ook de aansluiting op de houttaken gaf conflicten. De ritten en bezoeker zijn weggelaten. |
| Ruimtelijke variatie | De dolfijnen zwemmen nog 77,5% van de vrije fase in de wijzerhelft. Het doel was circa 70%. De bestaande routes en Nessiepatronen keren nog te vaak terug. |
| Herkenbaar gedrag | De vogelschaduwen en de reactie van de dolfijn zijn subtiel. De flitsen en het boven water komen van Nessie zijn op kleine schaal lastig te herkennen. Een onafhankelijke kijkproef ontbreekt. |
| Toestelproef | De tests liepen op TestLab Clean met het vergrendelscherm uit. De fysieke S25 en de zichtbaarheid onder One UI blijven open. |

Meer details staan in [FINAL_REVIEW.md](FINAL_REVIEW.md) en het [beeldbewijs](https://github.com/Sius101/Lagoon_Clock-releases/releases/tag/v1.4.0).
