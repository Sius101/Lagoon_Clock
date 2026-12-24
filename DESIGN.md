# Ontwerp

Scene gebruikt één Canvas-transformatie voor alle onderdelen. De straal is 500 eenheden. De basisafbeelding bevat de heuvels, het zand, de bodem en de stenen. Twee vooraf berekende lichtkaarten volgen de oever en bewegen enkele pixels met wisselende helderheid. Glinsteringen en kringen liggen boven de dieren. De palm levert ook het silhouet voor zijn slagschaduw.

Clock berekent de stand uit lokale seconden. De uurhoek is πt/21600. De minuuthoek groeit per minuut met π/30. De vier duwen beginnen bij 41, 46, 51 en 56 seconden. Een smoothstep van 3,5 seconden bestuurt zowel de boei als de snuit op 21 eenheden afstand.

Tussen duwen volgen de dieren een volledige boog met wisselende straal, snelheid en diepte. De fase varieert per minuut. De richting volgt de lokale raaklijn met een geleidelijke overgang naar de duwrichting. De staarten bewegen onafhankelijk. Het model heeft geen opgeslagen voortgang.

Lake plant een frame bij een zichtbare, geldige surface en verwijdert callbacks bij verlies van zichtbaarheid of surface. De previews tekenen via View en worden gepauzeerd bij het verlaten van de activiteit.
