package strategy;

public class CpfValidation implements ValidationStrategy {

    @Override
    public boolean isValid(String value) {
        if (value == null || !value.matches("\\d{11}")) return false;

        if (value.chars().distinct().count() == 1) return false;

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (value.charAt(i) - '0') * (10 - i);
            }
            int resto = 11 - (soma % 11);
            char digito1 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += (value.charAt(i) - '0') * (11 - i);
            }
            resto = 11 - (soma % 11);
            char digito2 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

            return digito1 == value.charAt(9) && digito2 == value.charAt(10);
        } catch (Exception e) {
            return false;
        }
    }
}
