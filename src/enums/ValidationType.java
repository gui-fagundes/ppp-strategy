package enums;

import strategy.*;

public enum ValidationType {
    CPF(new CpfValidation()),
    CNPJ(new CnpjValidation()),
    EMAIL(new EmailValidation()),
    PHONE(new PhoneValidation()),
    CEP(new CepValidation());

    private final ValidationStrategy strategy;

    ValidationType(ValidationStrategy strategy) {
        this.strategy = strategy;
    }

    public ValidationStrategy getStrategy() {
        return strategy;
    }
}
