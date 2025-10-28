package level_2.model;


import level_2.model.interfaces.AbstractCountryFactory;

import java.util.ArrayList;
import java.util.List;


public class Agenda {

    private List<Contact> contacts;

    public Agenda() {
        this.contacts = new ArrayList<>();
    }

    public void addContacts(String name, String phone, String address, AbstractCountryFactory factoryCountry) {

        contacts.add(new Contact(name, factoryCountry.createCountryCode(phone), factoryCountry.createCountryAddress(address)));

    }

    public void showContacts() {
        for (Contact c : contacts) {
            System.out.println(c.toString());
        }
    }

}
