package level_2.model.FrenchFactory;

import level_2.model.interfaces.Address;

public class FranceAddressCodeFactory implements Address {
    private String addressCode = "Rue ";
    private String address;

    public FranceAddressCodeFactory(String address) {
        this.address =   address;

    }
    @Override
    public String addressFormat() {
        return this.addressCode + this.address;
    }

}
