# LAGOON 1.1

Scene gebruikt één Canvas-transformatie voor de wallpaper en beide previews. De straal is 500 eenheden. Art.java genereert de bodem, de palm, een los zacht kruinsilhouet en vier houtstukken. De lichtkaarten volgen de oever en sluiten het eiland uit. Twee hergebruikte rasters vervormen het licht lokaal. De dieren worden van diep naar ondiep geschilderd. Glans, palmschaduw en hout liggen erboven.

Clock berekent alle poses uit lokale seconden. De uurhoek is πt/21600. De minuuthoek groeit per minuut met π/30. De vier duwen beginnen bij 41, 46, 51 en 56 seconden. Een smoothstep van 3,5 seconden bestuurt de houthoek en snuit. De snuit ligt op de lokale houtflank (−breedte, 0), inclusief de actuele draaiing van het hout. De sprites hebben vier pixels per scène-eenheid. Het anker ligt op pixel (96, 168).

Na de duw duikt het dier onder het hout. Variërende bogen sturen de zwemroute. In afwisselende minuten delen dolfijnen 1 en 2 of 2 en 3 een bocht, waarna ze uit elkaar zwemmen. De richting volgt de lokale raaklijn en gaat bij contact over in de duwrichting. De dieren blijven zonder opgeslagen voortgang reproduceerbaar.

Cadence gebruikt Choreographer voor beide renderpaden met een doel van 30 beelden per seconde. De callbacks stoppen zodra de preview of surface wegvalt. Debug logt onder Lagoon de zichtbaarheid, het framenummer, het interval in microseconden en de berekende tijd. De release gebruikt uitsluitend de lokale tijd.
