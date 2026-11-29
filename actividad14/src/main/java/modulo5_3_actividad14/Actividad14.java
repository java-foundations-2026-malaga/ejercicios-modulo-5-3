package modulo5_3_actividad14;

public class Actividad14 {

    public static void main(String[] args) {

        String role = "editor";

        switch (role) {

            case "admin":
                System.out.println("Full access");
                break;

            case "editor":
            case "author":
                System.out.println("Write access");
                break;

            case "viewer":
            case "guest":
                System.out.println("Read access");
                break;

            default:
                System.out.println("No access");
                break;
        }

    }

}