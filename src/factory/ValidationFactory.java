package factory;

import enums.ValidationType;
import strategy.ValidationStrategy;

public class ValidationFactory {

    public static ValidationStrategy getValidator(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Valor não pode ser nulo");
        }

        if (value.matches("\\d{11}")) {
            return ValidationType.CPF.getStrategy();
        } else if (value.matches("\\d{14}")) {
            return ValidationType.CNPJ.getStrategy();
        } else if (value.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            return ValidationType.EMAIL.getStrategy();
        } else if (value.matches("^\\(\\d{2}\\) ?9?\\d{4}-\\d{4}$")) {
            return ValidationType.PHONE.getStrategy();
        } else if (value.matches("^\\d{5}-?\\d{3}$")) {
            return ValidationType.CEP.getStrategy();
        }

        throw new IllegalArgumentException("Nenhuma strategy encontrada para o valor informado: " + value);
    }
}
