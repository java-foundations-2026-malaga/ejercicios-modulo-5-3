
package modulo5_3_actividad13;

public class Actividad13 {

    public static void main(String[] args) {

        String color = "green";

        switch (color) {

            case "red":
                System.out.println("Stop");
                break;

            case "yellow":
                System.out.println("Caution");
                break;

            case "green":
                System.out.println("Go");
                break;

            default:
                System.out.println("Invalid color");
                break;
        }

    }

}