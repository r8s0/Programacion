package hojaEjercicios_arrays;

import java.util.Arrays;

public class E14_sinRepetidos {
    
    static int[] sinRepetidos(int t[]){

        int[] sinCopias = new int[0];
        
        for (int elemento : t){
            Arrays.copyOf(sinCopias, sinCopias.length + 1);
            sinCopias[sinCopias.length - 1] = elemento;
        }
        
        return sinCopias;
    }
    
    public static void main(String[] args) {
        int[] t = {1, 7, 2, 3, 2, 7, 0, 7, 1, 3, 4, 2, 3, 5};
    }
}
