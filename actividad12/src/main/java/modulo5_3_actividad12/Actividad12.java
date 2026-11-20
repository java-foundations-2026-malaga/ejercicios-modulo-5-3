package modulo5_3_actividad12;

public class Actividad12 {
    public static void main(String[] args) {
        char grade = 'B';
        // TODO: clasifica la nota.
        //Usa un switch sobre grade: 'A' → Excelente; 'B' → Muy bien; 'C' → Bien; 'D' → Suficiente; 'F' → 
        //Insuficiente; cualquier otra letra → Nota no válida.
        switch (grade) {
        case 'A' :
        	System.out.println("Excelente");
            break;
        case 'B' :
        	System.out.println("Muy bien");
           break;
        case 'C' :
        	System.out.println("Bien");
           break;
        case 'D' :
        	System.out.println("Suficiente");
           break; 
        case 'F' :
        	System.out.println("Insuficiente");
           break; 
        default:
            System.out.println("Nota no válida");
    }
    }
}
