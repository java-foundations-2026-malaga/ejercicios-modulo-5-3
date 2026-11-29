
package modulo5_3_actividad08;

public class Actividad08 {

    public static void main(String[] args) {

        String day = "Wednesday";

        switch (day) {

            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                System.out.println("Entre semana");
                break;

            case "Saturday":
            case "Sunday":
                System.out.println("Fin de semana");
                break;

            default:
                System.out.println("Día no válido");
                break;
        }

    }

}