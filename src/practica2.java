public class practica2 {
}
    import java.util.Arrays;
    // Función que verifica si dos palabras son anagramas
    public static boolean sonAnagramas(String palabra1, String palabra2) {
        // Normalizamos: todo a minúsculas y quitamos espacios
        String p1 = palabra1.toLowerCase().replaceAll("\\s+", "");
        String p2 = palabra2.toLowerCase().replaceAll("\\s+", "");

        // Si son exactamente iguales, no son anagramas
        if (p1.equals(p2)) {
            return false;
        }

        // Si las longitudes no coinciden, no son anagramas
        if (p1.length() != p2.length()) {
            return false;
        }

        // Convertimos a arreglos de caracteres
        char[] arr1 = p1.toCharArray();
        char[] arr2 = p2.toCharArray();

        // Ordenamos los arreglos
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Comparamos los arreglos
        return Arrays.equals(arr1, arr2);
    }

    // Método principal para probar
    
    public static void main(String[] args) {
        System.out.println(sonAnagramas("roma", "amor"));   // true
        System.out.println(sonAnagramas("Roma", "Amor"));   // true (ignora mayúsculas)
        System.out.println(sonAnagramas("perro", "perro")); // false (son iguales)
        System.out.println(sonAnagramas("hola", "halo"));   // false
    }


        
    


