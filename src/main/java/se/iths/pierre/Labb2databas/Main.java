package se.iths.pierre.Labb2databas;

import java.time.LocalDate;

public class Main {
    static void main() {


        Section hr = new Section(1, "HR");
        Section administration = new Section(2, "Administration");
        Section restaurang = new Section(3, "Restaurang | Ingen personal");
        Section stad = new Section(4, "Städ");
        Section koket = new Section(32, "Köket");
        Section extra = new Section(22, "Extra");

        Personal Anna = new Personal(31, "Anna", "Larsson", "anna.larsson@yahoo.se", hr.getSectionid());
        Personal Bo = new Personal(32, "Knut", "Persson", "knut.persson@yahoo.se", koket.getSectionid());
        Personal Sara = new Personal(33, "Sara", "Davidsson", "sara.davidsson@yahoo.se", administration.getSectionid());
        Personal Lisa = new Personal(34, "Lisa", "Knutsson", "lisa.knutsson@yahoo.se", administration.getSectionid());
        Personal Knut = new Personal(35, "Knut", "Persson", "knut.persson@yahoo.se", extra.getSectionid());

        Accescard kort01 = new Accescard(43, "kort-01", LocalDate.parse("2026-01-12"), LocalDate.parse("2026-05-12"), 31);
        Accescard kort02 = new Accescard(44, "kort-02", LocalDate.parse("2026-04-24"), LocalDate.parse("2026-07-25"), 30);
        Accescard kort03 = new Accescard(45, "kort-03", LocalDate.parse("2026-03-25"), LocalDate.parse("2026-06-23"), 29);
        Accescard kort04 = new Accescard(46, "kort-04", LocalDate.parse("2026-04-22"), LocalDate.parse("2026-06-12"), 28);
        Accescard kort05 = new Accescard(47, "kort-05", null, null, null);
        Accescard kort06 = new Accescard(48, "kort-06", null, null, null);

        Accescard[] passerkort = {kort01, kort02, kort03, kort04, kort05, kort06};

        for (Accescard kort : passerkort) {
            Integer personId = kort.getPersonalId();


            if (personId == null) {

                IO.println(kort.getCardNumber() + " | Odelat");
            } else {
                IO.println(kort.getCardNumber() + " | Person-ID: " + personId);

            }
        }

        Personal[] anstallda = {Anna, Bo, Sara, Lisa, Knut};
        for (Personal personal : anstallda) {
            IO.println(personal.getFirstName() + " " + personal.getLastName());

        }


        Section[] avdelningar = {hr, administration, restaurang, stad, koket, extra};

        for (Section avdelning : avdelningar) {
            IO.println(avdelning.getSectionid() + " - " + avdelning.getsectionName());


        }


    }
}


