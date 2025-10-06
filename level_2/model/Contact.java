package level_2.model;

import level_2.model.interfaces.Address;
import level_2.model.interfaces.Phone;

public class Contact {
    private String name;
    private Phone phone;
    private Address address;

    public Contact(String name, Phone phone, Address address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Contact [name=" + name + ", phone=" + phone.phoneFormat() + ", address=" + address.addressFormat() + "]";
    }


}
