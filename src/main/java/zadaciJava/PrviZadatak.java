package zadaciJava;

import java.util.Random;

public class PrviZadatak {

    public static void main (String[] args) {

        final int ARRAY_LENGTH = 8;
        final int MAX = 100;

        int[] array = new int[ARRAY_LENGTH];
        Random random = new Random();

        System.out.print("Array: ");
        for (int i = 0; i < array.length ; i++) {
            array[i] = random.nextInt(MAX);
            System.out.print("" + array[i] + " ");
        }
    }
}
