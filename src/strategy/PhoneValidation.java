package strategy;

public class PhoneValidation implements ValidationStrategy {

    @Override
    public boolean isValid(String value) {
        return value != null && value.matches("^\\(\\d{2}\\) ?9?\\d{4}-\\d{4}$");
    }
}
