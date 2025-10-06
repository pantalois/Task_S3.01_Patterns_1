package level_2.model.FrenchFactory;

import level_2.model.interfaces.AbstractCountryFactory;
import level_2.model.interfaces.Address;
import level_2.model.interfaces.Phone;

public class FranceFactory implements AbstractCountryFactory {


    @Override
    public Phone createCountryCode(String phoneNumber) {
        return new FrancePhoneCodeFactory(phoneNumber);
    }

    @Override
    public Address createCountryAddress (String address) {
        return new FranceAddressCodeFactory(address);
    }

}
