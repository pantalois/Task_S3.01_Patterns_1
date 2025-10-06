package level_2.model.FrenchFactory;

import level_2.model.interfaces.Phone;

public class FrancePhoneCodeFactory implements Phone {

    private String phoneCode = "+33 ";
    private String phoneNumber;

    public FrancePhoneCodeFactory(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String phoneFormat(){
        return this.phoneCode + this.phoneNumber;
    }
}
