# LAGOON 1.4.0 · Little Wonders

Het programma gebruikt 120 lokale klokminuten. De tijden voor het hout blijven 41, 46, 51 en 56 s. Iedere taak duurt 3,5 s en brengt één stuk 6° verder. De palmschaduw volgt het uur. De eigenaar volgt de reeks ABCN, BACN, BACN, ABCN, ABCN, ACBN, ACBN, ABCN, ABCN, BACN, BACN, ABCN. De letters staan in de volgorde van de houtradii 140, 230, 320, 410. Nessie bedient steeds het buitenste stuk. Het binnenste stuk wordt in 39 van de 120 minuten getrokken. Minuut 0 gebruikt een duw.

World.Frame gebruikt de actuele minuut en seconde voor de zichtbare effecten. Clock.Pose gebruikt per dier zijn eigen taakgrenzen. Na de vrijgave geldt de volgende doelrij met een negatieve aanlooptijd. De lookup is stateloos en gebruikt floorMod, ook rond middernacht. De uitgangshouding houdt rekening met de werkelijke yaw, trekzijde en het vrijmaken van de flank. Een variant verschuift de activiteit tussen seconde 8 en 30 met een maximum van 1,2 s. De aanloop en aankomst blijven onaangetast.

## Regie van de testversie

Het volledige rooster staat in dist/v1.4/programma.csv. De kolom routes geeft de knopen in het wijzerframe per houtindex. De tabel is een export van de gebruikte selectie. De oorspronkelijke 12-minutenbasis blijft grotendeels aanwezig. De gesynchroniseerde zuidboog in minuut 0, de diagonale oversteek van het derde dier, de kortere binnenbocht PASSAGE en de rustige varianten SLOW en BAY geven extra variatie. De afzonderlijke tempo- en diepteprofielen zijn afgestemd op die uitwegen. De bedoelde zes families, vier zones en onafhankelijke Nessie-regie zijn nog niet volledig gerealiseerd.

- Vissen in minuten 5, 15, 28, 38, 51, 64, 74, 87, 97 en 110. De 25 visjes volgen een boog met vaste offsets. De groep splitst rond 12,5–15,5 s en sluit rond 23 s. De richting wisselt. De gekozen ankers zijn naar de bestaande dolfijnroutes verschoven. Dezelfde reactie is niet bij alle passages overtuigend.
- Vogels in minuten 7, 22, 36, 53, 68, 83, 99 en 114. Vijf schaduwen volgen een rechte wereldbaan tussen 1 en 19 s. Een aangewezen dolfijn kantelt tijdens de passage. Er is geen afzonderlijke achtervolgingsroute.
- Waarneming in minuten 19, 45, 80 en 106. De kop en hals worden boven de waterlichten getekend tussen 14 en 25 s. De dieptecorrectie begint later, bij 18 s, om de houtpassage vrij te houden. Drie korte flitsen bij 18,5, 20 en 21,5 s. Het eigen korrelbeeld verschijnt tussen 21 en 28 s. De foto wordt onderdrukt bij onvoldoende ruimte.

## Afgebroken proeven

De balproef in minuut 2 is opgenomen in dist/v1.4/balproef.mp4. De overige links hadden oever- en contactconflicten. Het volledige traject is daarom uit de liveversie gehouden. Er is geen actieve baltoestand. De beproefde zes strandcentra waren P(R+4, 60° × k) voor k 0–5, met R 487,75 / 515,78 / 500,90 / 509,17 / 499,33 / 506,42.

De afzonderlijke taxiproef gebruikte de strandhoeken 150°, 185°, 340° en 20°, met eilandzitplekken P(47,160°) en P(47,0°). De ingang en uitweg van verscheidene vaarsporen misten veiligheidsmarge. De bezoeker en alle ritten zijn buiten de APK gelaten. De 24 oorspronkelijk voor bal en taxi gereserveerde minuten gebruiken de reguliere routes.
