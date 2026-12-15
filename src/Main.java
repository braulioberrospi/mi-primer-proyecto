
public class Main {

    public static void main(String[] args) {

        double numero1 = 20;
        double numero2 = 5;
        char operador = '+';

        double resultado = 0;

        switch (operador) {

            case '+':
                resultado = numero1 + numero2;
                break;

            case '-':
                resultado = numero1 - numero2;
                break;

            case '*':
                resultado = numero1 * numero2;
                break;

            case '/':
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    System.out.println("Error: division por cero");
                    return;
                }
                break;

            default:
                System.out.println("Operador no valido");
                return;
        }

        System.out.println("========================");
        System.out.println("   CALCULADORA JAVA");
        System.out.println("========================");

        System.out.println("Numero 1: " + numero1);
        System.out.println("Numero 2: " + numero2);
        System.out.println("Operacion: " + operador);
        System.out.println("Resultado: " + resultado);

        System.out.println("========================");
        System.out.println("Calculo completado");
    }
}
