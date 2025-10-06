package level_2;

import level_2.model.Agenda;
import level_2.model.FrenchFactory.FranceFactory;
import level_2.model.SpanishFactory.SpainFactory;

public class Main {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        SpainFactory spanishFactory = new SpainFactory();
        FranceFactory franceFactory = new FranceFactory();


        agenda.addContacts("Lois", "639754735", "Castelao Nº8", spanishFactory);
        agenda.addContacts("Louis", "897876345", "Napoleon Nº23", franceFactory);
        agenda.showContacts();

    }
}
