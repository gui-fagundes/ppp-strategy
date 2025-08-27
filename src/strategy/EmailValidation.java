package strategy;

public class EmailValidation implements ValidationStrategy {

    @Override
    public boolean isValid(String value) {
        return value != null && value.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }
}
