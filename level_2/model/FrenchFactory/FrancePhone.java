package level_2.model.FrenchFactory;

import level_2.model.interfaces.Phone;

public class FrancePhone implements Phone {

    private String phoneCode = "+33 ";
    private String phoneNumber;

    public FrancePhone(String rawPhoneNumber) {
        if (rawPhoneNumber == null || rawPhoneNumber.isBlank()) {
            throw new IllegalArgumentException("El número de teléfono no puede ser nulo o vacío");
        }

        String normalized = rawPhoneNumber.replaceAll("\\s+", "");

        if (!normalized.matches("\\d{10}")) {
            throw new IllegalArgumentException("Teléfono francés inválido. Debe tener exactamente 10 dígitos numéricos.");
        }

        this.phoneNumber = normalized.substring(1);
    }

    @Override
    public String phoneFormat(){
        return this.phoneCode + this.phoneNumber;
    }
}
