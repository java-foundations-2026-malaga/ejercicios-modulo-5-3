package modulo5_3_actividad11;

public class Actividad11 {

    public static void main(String[] args) {

        double first = 10;

        double second = 5;

        char operation = '+';

        double resultado;

        switch (operation) {

            case '+':
                resultado = first + second;
                System.out.println("Resultado: " + resultado);
                break;

            case '-':
                resultado = first - second;
                System.out.println("Resultado: " + resultado);
                break;

            case '*':
                resultado = first * second;
                System.out.println("Resultado: " + resultado);
                break;

            case '/':
                resultado = first / second;
                System.out.println("Resultado: " + resultado);
                break;

            default:
                System.out.println("Operación no válida");
                break;
        }

    }

}