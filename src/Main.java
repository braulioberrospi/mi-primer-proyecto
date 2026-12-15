package src;

public class Main {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        double a = 10.0;
        double b = 5.0;

        System.out.println("Numeros: " + a + " y " + b);
        System.out.println("Operador: + | Resultado: " + calc.sumar(a, b));
        System.out.println("Operador: - | Resultado: " + calc.restar(a, b));
        System.out.println("Operador: * | Resultado: " + calc.multiplicar(a, b));
        System.out.println("Operador: / | Resultado: " + calc.dividir(a, b));

        try {
            System.out.println("Intentando dividir " + a + " entre 0...");
            double resultadoCero = calc.dividir(a, 0);
            System.out.println("Operador: / | Resultado: " + resultadoCero);
        } catch (IllegalArgumentException e) {
            System.out.println("Validacion correcta: " + e.getMessage());
        }
    }
}
