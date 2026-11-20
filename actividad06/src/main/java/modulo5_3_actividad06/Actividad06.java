package modulo5_3_actividad06;

public class Actividad06 {
    public static void main(String[] args) {
        int grade = 11;
        // TODO: implementa el switch.
        //Usa un switch sobre grade para mostrar: 9 → Es alumno de primer año; 10 → Es alumno de segundo año; 
        //11 → Es alumno de tercer año; 12 → Es alumno de cuarto año; cualquier otro valor → No es alumno de 
        //secundaria.
        switch (grade) {
        case 9:
            System.out.println("Es alumno de primer año");
            break;
        case 10:
            System.out.println("Es alumno de segundo año");
            break;
        case 11:
            System.out.println("Es alumno de tercer año");
            break;
        case 12:
            System.out.println("Es alumno de cuarto año");
            break;
        default:
            System.out.println("No es alumno de secundaria");
    }
    }
}
