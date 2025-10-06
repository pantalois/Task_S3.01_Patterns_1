package level_2.model.interfaces;

public interface AbstractCountryFactory {

    Address createCountryAddress(String address);
    Phone createCountryCode(String phoneNumber);
}
