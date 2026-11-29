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
        break;

    case '-':
        resultado = first - second;
        break;

    case '*':
        resultado = first * second;
        break;

    case '/':
        resultado = first / second;
        break;

    default:
        System.out.println("Operación no válida");
        return;
}

System.out.println("Resultado: " + resultado);
    }
}
