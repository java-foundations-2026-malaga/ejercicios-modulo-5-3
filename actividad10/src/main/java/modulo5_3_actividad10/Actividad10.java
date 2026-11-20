package modulo5_3_actividad10;

public class Actividad10 {
    public static void main(String[] args) {
        int month = 9;
        // TODO: agrupa los casos.
        //Usa un switch sobre month agrupando casos: febrero (2) tiene 28 días; abril, junio, septiembre y 
        //noviembre (4, 6, 9, 11) tienen 30 días; el resto de meses (1, 3, 5, 7, 8, 10, 12) tienen 31 días. 
        //Para cualquier otro valor imprime Mes no válido.
        switch (month) {
        case 2 :
        	System.out.println("28 días");
            break;
        case 4, 6, 9, 11:
        	System.out.println("30 días");
            break;
        case 1, 3, 5, 7, 8, 10, 12:
        	System.out.println("31 días");
            break;
        default:
            System.out.println("Mes no válido");
    }
    }
}
