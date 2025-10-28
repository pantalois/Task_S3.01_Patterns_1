package level_2.model.SpanishFactory;

import level_2.model.interfaces.Phone;

public class SpainPhone implements Phone {

    private String phoneCode = "+34 ";
    private String phoneNumber;

    public SpainPhone(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("El número de teléfono no puede ser nulo o vacío");
        }

        String normalized = phoneNumber.replaceAll("\\s+", "");

        if (!normalized.matches("\\d{9}")) {
            throw new IllegalArgumentException("Número de teléfono español inválido. Debe tener exactamente 9 dígitos numéricos.");
        }
        this.phoneNumber = normalized;
    }

    @Override
    public String phoneFormat(){
        return this.phoneCode + this.phoneNumber;
    }
}
