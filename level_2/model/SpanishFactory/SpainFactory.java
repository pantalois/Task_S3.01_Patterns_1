package level_2.model.SpanishFactory;

import level_2.model.interfaces.AbstractCountryFactory;
import level_2.model.interfaces.Address;
import level_2.model.interfaces.Phone;

public class SpainFactory implements AbstractCountryFactory {


    @Override
    public Phone createCountryCode(String phoneNumber) {
        return new SpainPhoneCodeFactory(phoneNumber);
    }

    @Override
    public Address createCountryAddress (String address) {
        return new SpainAddressCodeFactory(address);
    }

}
