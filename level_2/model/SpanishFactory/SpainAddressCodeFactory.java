package level_2.model.SpanishFactory;

import level_2.model.interfaces.Address;

public class SpainAddressCodeFactory implements Address {
    private String addressCode = "Calle ";
    private String address;

    public SpainAddressCodeFactory(String address) {
        this.address =   address;

    }

    @Override
    public String addressFormat() {
        return this.addressCode + this.address;
    }

}
