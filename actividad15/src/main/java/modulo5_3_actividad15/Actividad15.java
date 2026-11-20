package modulo5_3_actividad15;

public class Actividad15 {
    public static void main(String[] args) {
        int level = 2;
        // TODO: usa fall through intencionadamente.
        //Usa un switch sobre level sin break entre los casos, de modo que cada nivel recibe su recompensa y 
        //las de todos los niveles superiores: case 1 imprime Recompensa nivel 1, case 2 imprime Recompensa 
        //nivel 2 y case 3 imprime Recompensa nivel 3. Con level = 2 deben aparecer las recompensas 2 y 3.
        switch (level) {
        case 1 :
        	System.out.println("Recompensa nivel 1");
        case 2 :
        	System.out.println("Recompensa nivel 2");
        case 3 :
        	System.out.println("Recompensa nivel 3");
        	break;
        default:
            System.out.println("No access");
    }
    }
}
