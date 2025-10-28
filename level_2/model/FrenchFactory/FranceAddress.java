package level_2.model.FrenchFactory;

import level_2.model.interfaces.Address;

public class FranceAddress implements Address {
    private String addressCode = "Rue ";
    private String address;

    public FranceAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("La dirección no puede ser nula o vacía");
        }
        this.address = address.trim();
    }

    @Override
    public String addressFormat() {
        return this.addressCode + this.address;
    }

}
