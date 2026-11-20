package modulo5_3_actividad09;

public class Actividad09 {
    public static void main(String[] args) {
        char option = 'B';
        int aCount = 0;
        int bCount = 0;
        int cCount = 0;
        // TODO: incrementa y muestra los contadores.
        //Usa un switch sobre option para incrementar aCount, bCount o cCount según sea 'A', 'B' o 'C'. 
        //Después imprime los tres contadores, uno por línea, con el formato de la salida esperada
        switch (option) {
        case 'A' :
        	aCount++;
            System.out.println("aCount: "+aCount+"\nbCount: "+bCount+"\ncCount: "+cCount);
            break;
        case 'B':
        	bCount++;
        	System.out.println("aCount: "+aCount+"\nbCount: "+bCount+"\ncCount: "+cCount);
            break;
        case 'C':
        	cCount++;
        	System.out.println("aCount: "+aCount+"\nbCount: "+bCount+"\ncCount: "+cCount);
            break;
        default:
            System.out.println("Día no válido");
    }
    }
}
