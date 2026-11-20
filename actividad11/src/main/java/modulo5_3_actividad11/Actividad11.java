package modulo5_3_actividad11;

public class Actividad11 {
    public static void main(String[] args) {
        double first = 10;
        double second = 5;
        char operation = '+';
        // TODO: realiza la operación.
        //Usa un switch sobre operation ('+', '-', '*' o '/') para calcular el resultado con first y second, 
        //e imprime Resultado: <resultado> (valor double). Para cualquier otra operación imprime Operación no válida.
        double resultado = 0.0;
        switch (operation) {
        case '+' :
        	 resultado = first + second;
        	System.out.println("Resultado: "+ resultado);
            break;
        case '-' :
        	resultado = first - second;
       		System.out.println("Resultado: "+ resultado);
           break;
        case '*' :
        	resultado = first * second;
       		System.out.println("Resultado: "+ resultado);
           break;
        case '/' :
        	resultado = first / second;
       		System.out.println("Resultado: "+ resultado);
           break;   
        default:
            System.out.println("Operación no válida");
    }
    }
}
