package strategy;

public class CnpjValidation implements ValidationStrategy {

    @Override
    public boolean isValid(String value) {
        if (value == null || !value.matches("\\d{14}")) return false;

        if (value.chars().distinct().count() == 1) return false;

        try {
            int[] peso1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
            int[] peso2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

            int soma = 0;
            for (int i = 0; i < 12; i++) {
                soma += (value.charAt(i) - '0') * peso1[i];
            }
            int resto = soma % 11;
            char digito1 = (resto < 2) ? '0' : (char) ((11 - resto) + '0');

            soma = 0;
            for (int i = 0; i < 13; i++) {
                soma += (value.charAt(i) - '0') * peso2[i];
            }
            resto = soma % 11;
            char digito2 = (resto < 2) ? '0' : (char) ((11 - resto) + '0');

            return digito1 == value.charAt(12) && digito2 == value.charAt(13);
        } catch (Exception e) {
            return false;
        }
    }
}
