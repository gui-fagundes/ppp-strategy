package strategy;

public class CepValidation implements ValidationStrategy {

    @Override
    public boolean isValid(String value) {
        return value != null && value.matches("^\\d{5}-?\\d{3}$");
    }
}
