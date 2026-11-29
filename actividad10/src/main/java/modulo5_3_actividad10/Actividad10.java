
package modulo5_3_actividad10;

public class Actividad10 {

    public static void main(String[] args) {

        int month = 9;

        switch (month) {

            case 2:
                System.out.println("28 días");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 días");
                break;

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 días");
                break;

            default:
                System.out.println("Mes no válido");
                break;
        }

    }

}