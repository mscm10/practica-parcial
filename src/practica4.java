import java.util.Scanner;

public class practica4 {
    // funcion que verifica si es primo
     public static boolean esprimo(int numero) {
        if ( numero <= 1 ) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0 ) {
                return false;
            }
         }
           return true;
     }
    
    // metodo para probar la funcion 
   
    public static void main(String[ ] args){
         Scanner input = new Scanner(System.in);

        // Parte 1: el usuario puede probar varios números
        System.out.println("=== Verificación de números primos ===");
        System.out.println("Ingresa los números que quieras comprobar.");
        System.out.println("Escribe 0 para terminar.");

        while (true) {
            System.out.print("Ingrese un número (0 para salir): ");
            int numero = input.nextInt();

            if (numero == 0) {
                System.out.println("Finalizando verificación de números...");
                break; // salimos del ciclo
            }

            if (esprimo(numero)) {
                System.out.println(numero + " es un número primo.");
            } else {
                System.out.println(numero + " no es un número primo.");
            }
        }


// parte 2: lista de numeros primos hast el 100

        int limite = 100; // definimos el limite 
        System.out.println("numeros primos hasta " + limite + ":");
       
        for (int i = 2; i <= limite ; i++){
            if (esprimo(i)){
                System.out.println(i);
            }
        }
        input.close();
    }
}