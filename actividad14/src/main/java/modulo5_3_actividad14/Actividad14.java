package modulo5_3_actividad14;

public class Actividad14 {
    public static void main(String[] args) {
        String role = "editor";
        // TODO: agrupa los roles.
        //Usa un switch sobre role agrupando los roles que comparten permisos: "admin" → Full access; "editor" 
        //y "author" → Write access; "viewer" y "guest" → Read access; cualquier otro → No access.
        switch (role) {
        case "admin" :
        	System.out.println("Full access");
            break;
        case "editor", "author" :
        	System.out.println("Write access");
           break;
        case "viewer", "guest" :
        	System.out.println("Read access");
           break;
        default:
            System.out.println("No access");
    }
    }
}
