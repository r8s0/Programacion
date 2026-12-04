package hojaEjercicios_arrays;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class E12_apuestas_V5 {
   
    /* ENUNCIADO:
    -- Definir una función que tome como parámetros dos tablas, la primera 
    con los 6 números de una apuesta de la primitiva, y la segunda (ordenada) 
    con los 6 núrneros de la combina ción ganadora. La función devolverá el 
    número de aciertos. 
    -- La Lotería Primitiva es un juego de azar que consiste en elegir 6 números diferentes entre 1 y 49,
    con el objetivo de acertar la combinación ganadora en el sorteo correspondiente. Notas:
        ·Puedes utilizar los métodos que necesites de la clase Arrays, excepto los que realizan copia
    de arrays
    -- V5: Debes controlar que los valores sean correctos (números entre 1 y 49) y que no hay
    valores repetidos en ninguno de los arrays.
    */
    
    /**
     * Funcion numAciertos
     * Cuenta la cantidad de numeros acertados
     * @param apuesta - Es la tabla donde se almacena la apuesta del jugador.
     * @param combGanadora - Es la tabla donde se almacena la apuesta ganadora.
     * @return - Devuelve la cantidad de numeros acertados
     */
    static int numAciertos (int[] apuesta, int[] combGanadora){
        int aciertos = 0;
        
        for(int i = 0; i < apuesta.length; i++){
            
            for(int j = 0; j < combGanadora.length; j++){
                
                if (apuesta[i] == combGanadora[j]){
                    aciertos++;
                }
                
            }
            
        }
        
        return aciertos;
    }
    
    /**
     * Funcion main
     * Declara la tabla "apuesta" y la tabla "combGanadora", además de llamar a las funciones necesarias para leer las tablas e imprimir el número de aciertos.
     * @param args 
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int numElemArray = 0;
        do{
            
            try{
                System.out.print("Introduce cuantos elementos deseas que tenga el array: ");
                numElemArray = sc.nextInt();
                if (numElemArray <= 0){
                    System.out.println("Error: introduce un numero mayor que cero.");
                }
            }catch(InputMismatchException e){
                System.out.print("Error: introduce un numero mayor que cero.");
                sc.nextLine();
            }
            
        }while(numElemArray <= 0);
        
        System.out.println("");
        
        int[] apuesta = new int[numElemArray];
        int num = 0;
        boolean valido = false;
        
        for(int i = 0; i < apuesta.length; i++){
            
            do{
                
                try{
                    System.out.print("Introduce el elemento " + (i + 1) + " de la tabla: ");
                    num = sc.nextInt();
                    if (num <= 49 && num >= 1){
                        valido = true;
                    }
                    else{
                        System.out.println("Error: el elemento debe estar comprendido entre 1 y 49. Prueba de nuevo.");
                    }
                } catch(InputMismatchException e){
                    System.out.println("Error: introduce un numero entero. ");
                    sc.nextLine();
                }
                
            }while(!valido);
            
            valido = false;
            apuesta[i] = num;
        }
        System.out.println("");
        
        int[] combGanadora = new int[numElemArray];
        
        boolean existe = false;
        
        for (int i = 0; i < combGanadora.length; i++){
            if(!existe){
                combGanadora[i] = (int) ((Math.random() * 49) + 1);
                existe = true;
            }
            else{
                for(int j = 0; j < combGanadora.length; j++){
                    while(combGanadora[i] == combGanadora[j]){
                        combGanadora[j] = (int) ((Math.random() * 49) + 1);
                    }
                }
            }
             
        }
        Arrays.sort(combGanadora);
        
        System.out.println("");
        System.out.println("Apuesta: " + Arrays.toString(apuesta));
        
        System.out.println("La combinacion ganadora: " + Arrays.toString(combGanadora));
        System.out.println("");
        
        int aciertos = numAciertos(apuesta, combGanadora);
        System.out.println("Has acertado " + aciertos + " numeros.");
        
    }
}