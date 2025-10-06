package level_2.model.SpanishFactory;

import level_2.model.interfaces.Phone;

public class SpainPhoneCodeFactory implements Phone {

    private String phoneCode = "+34 ";
    private String phoneNumber;

    public SpainPhoneCodeFactory(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String phoneFormat(){
        return this.phoneCode + this.phoneNumber;
    }
}
