package modulo5_3_actividad09;

public class Actividad09 {

    public static void main(String[] args) {

        char option = 'B';

        int aCount = 0;
        int bCount = 0;
        int cCount = 0;

        switch (option) {

            case 'A':
                aCount++;
                break;

            case 'B':
                bCount++;
                break;

            case 'C':
                cCount++;
                break;
        }

        System.out.println("aCount: " + aCount);
        System.out.println("bCount: " + bCount);
        System.out.println("cCount: " + cCount);

    }

}