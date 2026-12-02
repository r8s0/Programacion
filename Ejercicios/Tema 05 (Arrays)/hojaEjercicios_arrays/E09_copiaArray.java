package hojaEjercicios_arrays;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class E09_copiaArray {
    
    /* ENUNCIADO:
    Implementa en java el método static int[] copiaArray (int[] arrayOrigen, 
    int numElemArray) que debe funcionar igual que el método copyOf de la 
    clase Arrays.
    */
    
    static int[] copiaArray (int[] arrayOrigen, int numElemArray){
        int[] copia = new int [numElemArray];
        
        for(int i = 0; i < arrayOrigen.length; i++){
            copia[i] = arrayOrigen[i];
        }
        return copia;
    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int numElemArray = 0;
        boolean valido = false;
        
        do{
            while(!valido){
                
                try{
                    System.out.print("Introduce cuantos elementos deseas que tenga el array: ");
                    numElemArray = sc.nextInt();
                    if(numElemArray > 0){
                        valido = true;
                    }
                    else{
                        System.out.println("Error: introduce un numero mayor que cero.");
                    }
                } catch(InputMismatchException e){
                    System.out.println("Error: introduce un numero positivo mayor que cero. ");
                    sc.nextLine();
                }
                
            }
            
        }while(numElemArray <= 0);
        
        int[] arrayOrigen = new int [numElemArray];
        
        valido = false; // Restablezco la variable valido a false porque la voy a volver a usar en este for.
        
        for(int i = 0; i < arrayOrigen.length; i++){
            
            do{
            
                while(!valido){
                
                    try{
                        System.out.println("Introduce el numero " + (i + 1) + " del array:");
                        arrayOrigen[i] = sc.nextInt();
                        if(arrayOrigen[i] > 0){
                            valido = true;
                        }
                        else{
                            System.out.println("Error: introduce un numero mayor que cero.");
                        }
                    } catch(InputMismatchException e){
                        System.out.println("Error: introduce un numero positivo mayor que cero. ");
                        sc.nextLine();
                    }
                
                }
                
            }while(numElemArray <= 0);
                     
        }
        
        System.out.println("El array original es: " + Arrays.toString(arrayOrigen));
        
        int[] copia = copiaArray(arrayOrigen, numElemArray);
        System.out.println("El array copiado es: " + Arrays.toString(copia));
        
    }
    
}
