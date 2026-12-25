# LAGOON 1.2

Scene gebruikt één Canvas-transformatie voor de wallpaper en beide previews. De straal is 500 eenheden. Art.java genereert de bodem, de palm, een los zacht kruinsilhouet en vier houtstukken. De lichtkaarten volgen de oever en sluiten het eiland uit. Twee hergebruikte rasters vervormen het licht lokaal. De dieren worden van diep naar ondiep geschilderd. Glans, palmschaduw en hout liggen erboven.

Clock berekent alle poses uit lokale seconden. De uurhoek is πt/21600. De minuuthoek groeit per minuut met π/30. De vier duwen beginnen bij 41, 46, 51 en 56 seconden. Een smoothstep van 3,5 seconden bestuurt de houthoek en snuit. De snuit ligt op de lokale houtflank (−breedte, 0), inclusief de actuele draaiing van het hout. De sprites hebben vier pixels per scène-eenheid. Het anker ligt op pixel (96, 168).

De volgende taak bepaalt de route. Elke vrije fase duurt 56,5 seconden en begint al tijdens de vorige minuut. Routes.java bevat getimede ankers ten opzichte van de houtas van de doelminuut. Clock past kubische Hermite-interpolatie toe tussen de ankers. De eindpunten volgen de werkelijke houtflank. De zwemrichting combineert de actuele raaklijn met een vertraagde richting van de romp. Bij contact volgt de snuit de duwrichting. De klok is de enige tijdbron.

| Minuut modulo 12 | Activiteit | Beweging |
| --- | --- | --- |
| 0, 7 | A · achtervolging | A versnelt langs de rechterkant. B volgt en neemt de ruimere bocht. Rond seconde 20 wijkt A naar links uit. |
| 1, 6 | C · ontmoeting | C vertraagt rechtsboven. Nessie buigt zijn hals naar C rond seconde 20. C buigt af en zwemt naar links. |
| 2, 11 | B · samen zwemmen | A en B komen rond seconde 12 naast elkaar, volgen de bocht en spreiden uit. |
| 3 | F · oppervlak | Nessie komt rechtsboven hoger in het water. Rond seconde 12 groeit een rimpel bij zijn kop. |
| 4, 8 | D · verstoppertje | A en C naderen links van het eiland vanaf verschillende kanten en wijken rond seconde 29 uiteen. |
| 5, 10 | E · duik | C zwemt rond seconde 21 onder de vaste rij door en komt links weer omhoog. |
| 9 | G · formatie | De drie dolfijnen verzamelen zich rechts, draaien in een groep naar beneden en spreiden zich. |

De bewegingen zijn gedefinieerd voor alle oriëntaties. De eerste twee dolfijnen gebruiken vaker een omloop dan de andere dieren. De dierdiepte, het zwemtempo en het moment in de activiteit bepalen de kleuren, vinbeweging, sporen en rimpels. Het model heeft geen opgeslagen voortgang.

Cadence gebruikt Choreographer voor beide renderpaden met een doel van 30 beelden per seconde. De callbacks stoppen zodra de preview of surface wegvalt. Debug logt onder Lagoon de zichtbaarheid, het framenummer, het interval in microseconden en de berekende tijd. De release gebruikt uitsluitend de lokale tijd.
