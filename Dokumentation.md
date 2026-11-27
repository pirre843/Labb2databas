# Datamodell

## Dokumentation av verksamheten i företaget gällande till Byggnaden.

Systemet måste hålla ordning på Antal Personal och Antal Passerkort till de i personalen samt Kortnummer.Samt ett kort
till varje anställd

Det som hör ihop är
Antal personal och personalensnamn, mailadress, Vilken avdelning personalen arbetar på. och om personalen har
passerkort eller inte. Max 1 per anställd. Ska var flera anställda på en avdelning. En avdelning med ingen anställd.

Tredje delen som hör ihop är Passerkort,kortnumren till passerkorten. När de utfäradas samt när utgående tid är på
passerkorten. Max 1 per anställd

Tre tabeller finns i det här programmet (laboration 2)
Section är tabellen (styr företaget)som har hand om alla avdelningar i företaget.

Nästa är pesonal tabellen med för och efternamn, mailadress. Avdelning de arbeta på.

Sedan är tabellen är Accescard. Numret på korten. När de utfärdas och utgående tid samt vem som använder
passerkortet.personalid.

Ställer en INNER JOIN fråga som visar för namn efternamn och vilken avdlning som personen arbetar på.

Ställer en LEFT JOIN fråga som visar alla avdelningars namn och de anställda , inklusive avdelningar utan anställda.

Foreign key till flera tabeller som används.
Section är huvudtabellen (Primary) Personal Foreign Key till section. Accescard är Foreign key till personal tabellen.

Jag gjort min java applikation som en spegling i consolen i databasen. Jag kör applikation Main klassen som jag skapade.

Jag skapade i min Section klass där skapade jag konstruktorna och getters och setters till avdelning (Section).

Sedan i main skapade jag Sectrion i Main klassen med alla avdelning och deras namn. samt AvdelningsId till varje
avdelning. >Som är det specifika numret till Varje avdelning som finns.

Jag skapde Personal klassen även i den klassen skapade jag konstruktorerna till personalens namn och mail och andra
uppgifter sam ett specifikt personalid till varje enskild personal.

Jag skapde Accescard klassen där jag skapade alla konstruktorerna till Accescard uppgifterna som specifikt kortnummerid
som är spcifikt till varje enskilt kort (passerkort) till de i personalen som har passerkort. Gjorde specifikt
personalid så kortet är specifigt till anställd och avdelning med kortnummer och person id nummer.

mina frågor  


