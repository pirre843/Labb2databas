## Laboration 2 del 2

## Kunduppgifter

filmuthyrnings företatagets filmer som de hyr ut till sina kunder som de har sparat i ett kelkylblad. Jag delar först
upp kunduppgifterna i en egen tabell. Med namnen Anna berg emailen anna@exempel.com samt telefonnumret 070-111 1111.
Erik Lind erik@example.com och 070-222 2222
Anna Berg, anna@exemple.com, 070-111 1111 Det är kunduppgifterna hör i hop med kunden/kunderna. En kund kan hyra en
eller flera filmer. Relationerna mellan blir one to many.
kunduppgifterna kommer se ut så här: email primary key eftersom den kopplas till kunden.

|För -efter namn | email (Pk)    Telefonnummer

Anna Berg | anna@example.com | 070-1111111| |

Erik Lind |erik@example.com| | 070-2222222 |        
Anna Berg |anna@example,com| |070-1111111 |

## Filmtitel och Speltid

Sedan delar jag in Filmtitel och Speltid i en egen tabell. Den tabellen innehåller då Filmtitel Stjärnresan med en
speltid på 119 min. och Månjakten med speltid på 99min.
Tabellen inehåller bara filmer. och dess speltid. Det går även att lägga till fler filmer om det behövs. kan då ändra
filmer och speltid. Filmen kan hyras av en eller flera kunder. one to many relation. Primary key är filmtitel den som
hyrsut till kund.Speltiden är FK i tabellen.

|Filmtitel (PK)| | Speltid (FK)|
|
|Stärnresan | | 119 min |

Månjakten | 99min

## Uthyrnings nummer och datum

Den tredje tabellen har då Uthyrningsnummer som är 101, 102 och 103. Datum när filmen hyrdes ut.2026-11-02, 2026-11-02
och 2026-11-05 Varje film får ett uthyrningsnummer som är koplat till filmen samt vilken datum som filmen hyrdes ut. En
kund kan hyra en eller flera filmer på en eller flera olika datum.Datumet blir Primary key ftersom kund kan hyra flera
filmer samma dag (datum) Det blir relation one to many.

|Uthyrningsnummer| (Fk) | Datum uthyrning (Pk)|
101                                            
102
103 |

                          |------   2026-11-02
                            ------2026-11-02
                          ------2026-11-05
                            |






