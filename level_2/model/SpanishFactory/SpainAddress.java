package level_2.model.SpanishFactory;

import level_2.model.interfaces.Address;

public class SpainAddress implements Address {
    private String addressCode = "Calle ";
    private String address;

    public SpainAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("La dirección no puede ser nula o vacía");
        }
        this.address =   address;
    }

    @Override
    public String addressFormat() {
        return this.addressCode + this.address;
    }

}
