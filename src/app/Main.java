package app;

import factory.ValidationFactory;
import strategy.ValidationStrategy;

public class Main {
    public static void main(String[] args) {
        String cpfValido = "52998224725";
        String cpfInvalido = "12345678901";
        String cnpjValido = "11444777000161";
        String cnpjInvalido = "12345678000199";
        String emailValido = "teste@dominio.com";
        String emailInvalido = "teste@dominio";
        String phoneValido = "(11) 98765-4321";
        String phoneInvalido = "11987654321";
        String cepValido = "12345-678";
        String cepInvalido = "1234567";

        validar(cpfValido);
        validar(cpfInvalido);
        validar(cnpjValido);
        validar(cnpjInvalido);
        validar(emailValido);
        validar(emailInvalido);
        validar(phoneValido);
        validar(phoneInvalido);
        validar(cepValido);
        validar(cepInvalido);

        try {
            validar("abcdefg");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void validar(String valor) {
        ValidationStrategy strategy = ValidationFactory.getValidator(valor);
        boolean valido = strategy.isValid(valor);
        System.out.println("Validando [" + valor + "]: " + (valido ? "Válido" : "Inválido"));
    }
}
