package modulo5_3_actividad08;

public class Actividad08 {
    public static void main(String[] args) {
        String day = "Wednesday";
        // TODO: implementa el switch.
        //Usa un switch sobre el String day: de Monday a Friday imprime Entre semana; Saturday y Sunday, 
        //Fin de semana; cualquier otro valor, Día no válido. 
        //Agrupa los casos que comparten mensaje (varios case seguidos o case "Saturday", "Sunday":).
        switch (day) {
        case "Monday", "Tuesday", "Wednesday", "Thrusday", "Friday" :
            System.out.println("Entre semana");
            break;
        case "Saturday", "Sunday":
            System.out.println("Fin de semana");
            break;
        default:
            System.out.println("Día no válido");
    }
    }
}
